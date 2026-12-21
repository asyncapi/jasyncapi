package com.asyncapi.examples.v3._0_0

import com.asyncapi.bindings.ros2.v0._1_0.operation.ROS2OperationBinding
import com.asyncapi.bindings.ros2.v0._1_0.operation.ROS2OperationQoSDurability
import com.asyncapi.bindings.ros2.v0._1_0.operation.ROS2OperationQoSHistory
import com.asyncapi.bindings.ros2.v0._1_0.operation.ROS2OperationQoSLiveliness
import com.asyncapi.bindings.ros2.v0._1_0.operation.ROS2OperationQoSPolicies
import com.asyncapi.bindings.ros2.v0._1_0.operation.ROS2OperationQoSReliability
import com.asyncapi.bindings.ros2.v0._1_0.operation.ROS2OperationRole
import com.asyncapi.bindings.ros2.v0._1_0.server.ROS2ServerBinding
import com.asyncapi.schemas.asyncapi.AsyncAPISchema
import com.asyncapi.schemas.asyncapi.Reference
import com.asyncapi.v3._0_0.model.Tag
import com.asyncapi.v3._0_0.model.channel.Channel
import com.asyncapi.v3._0_0.model.channel.message.Message
import com.asyncapi.v3._0_0.model.component.Components
import com.asyncapi.v3._0_0.model.info.Info
import com.asyncapi.v3._0_0.model.operation.Operation
import com.asyncapi.v3._0_0.model.operation.OperationAction
import com.asyncapi.v3._0_0.model.operation.reply.OperationReply
import com.asyncapi.v3._0_0.model.server.Server

class ROS2AsyncAPI: AbstractExampleValidationTest() {

    override fun specificationLocation(): String = "/examples/v3.1.0/ros2-asyncapi.yml"

    override fun expectedInfo(): Info {
        return Info.builder()
                .title("Turtlesim example for ROS 2")
                .version("1.0.0")
                .build()
    }

    override fun expectedServers(): Map<String, Any> {
        return mapOf(
                Pair("ros2",
                        Server.builder()
                                .host("none")
                                .protocol("ros2")
                                .protocolVersion("jazzy")
                                .bindings(mapOf(
                                        Pair("ros2",
                                                ROS2ServerBinding.builder()
                                                        .rmwImplementation("rmw_fastrtps_cpp")
                                                        .domainId(0)
                                                        .build()
                                        )
                                ))
                                .build()
                )
        )
    }

    override fun expectedChannels(): Map<String, Any> {
        return mapOf(
                Pair("CmdVel",
                        Channel.builder()
                                .address("/turtle1/cmd_vel")
                                .messages(mapOf(
                                        Pair("Twist", Reference("#/components/messages/Twist"))
                                ))
                                .build()
                ),
                Pair("SetPenRequest",
                        Channel.builder()
                                .address("/turtle1/set_pen")
                                .messages(mapOf(
                                        Pair("SetPenRequest", Reference("#/components/messages/SetPenRequest"))
                                ))
                                .build()
                ),
                Pair("SetPenReply",
                        Channel.builder()
                                .address(null)
                                .messages(mapOf(
                                        Pair("SetPenReply", Reference("#/components/messages/SetPenReply"))
                                ))
                                .build()
                )
        )
    }

    override fun expectedOperations(): Map<String, Any> {
        return mapOf(
                Pair("CmdVel",
                        Operation.builder()
                                .action(OperationAction.RECEIVE)
                                .channel(Reference("#/channels/CmdVel"))
                                .bindings(mapOf(
                                        Pair("ros2",
                                                ROS2OperationBinding.builder()
                                                        .role(ROS2OperationRole.SUBSCRIBER)
                                                        .node("/turtlesim")
                                                        .qosPolicies(ROS2OperationQoSPolicies.builder()
                                                                .history(ROS2OperationQoSHistory.UNKNOWN)
                                                                .reliability(ROS2OperationQoSReliability.RELIABLE)
                                                                .durability(ROS2OperationQoSDurability.VOLATILE)
                                                                .lifespan(-1)
                                                                .deadline(-1)
                                                                .liveliness(ROS2OperationQoSLiveliness.AUTOMATIC)
                                                                .leaseDuration(-1)
                                                                .build()
                                                        )
                                                        .build()
                                        )
                                ))
                                .build()
                ),
                Pair("SetPen",
                        Operation.builder()
                                .action(OperationAction.RECEIVE)
                                .channel(Reference("#/channels/SetPenRequest"))
                                .reply(OperationReply.builder()
                                        .channel(Reference("#/channels/SetPenReply"))
                                        .build()
                                )
                                .bindings(mapOf(
                                        Pair("ros2",
                                                ROS2OperationBinding.builder()
                                                        .role(ROS2OperationRole.SERVICE_SERVER)
                                                        .node("/turtlesim")
                                                        .build()
                                        )
                                ))
                                .build()
                )
        )
    }

    override fun expectedComponents(): Components {
        val uint8 = AsyncAPISchema.builder()
                .type("integer")
                .format("uint8")
                .build()
        val double = AsyncAPISchema.builder()
                .type("number")
                .format("double")
                .build()

        return Components.builder()
                .messages(mapOf(
                        Pair("Twist",
                                Message.builder()
                                        .tags(listOf(Tag.builder().name("msg").build()))
                                        .payload(AsyncAPISchema.builder()
                                                .type("object")
                                                .properties(mapOf(
                                                        Pair("linear", AsyncAPISchema.builder().ref("#/components/schemas/Vector3").build()),
                                                        Pair("angular", AsyncAPISchema.builder().ref("#/components/schemas/Vector3").build())
                                                ))
                                                .build()
                                        )
                                        .build()
                        ),
                        Pair("SetPenRequest",
                                Message.builder()
                                        .tags(listOf(Tag.builder().name("srv").build()))
                                        .payload(AsyncAPISchema.builder()
                                                .type("object")
                                                .properties(mapOf(
                                                        Pair("r", uint8),
                                                        Pair("g", uint8),
                                                        Pair("b", uint8),
                                                        Pair("width", uint8),
                                                        Pair("off", uint8)
                                                ))
                                                .build()
                                        )
                                        .build()
                        ),
                        Pair("SetPenReply",
                                Message.builder()
                                        .tags(listOf(Tag.builder().name("srv").build()))
                                        .payload(AsyncAPISchema.builder()
                                                .type("object")
                                                .build()
                                        )
                                        .build()
                        )
                ))
                .schemas(mapOf(
                        Pair("Vector3",
                                AsyncAPISchema.builder()
                                        .type("object")
                                        .properties(mapOf(
                                                Pair("x", double),
                                                Pair("y", double),
                                                Pair("z", double)
                                        ))
                                        .build()
                        )
                ))
                .build()
    }

}
