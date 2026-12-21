package com.asyncapi.bindings.ros2;

import com.asyncapi.bindings.BindingTest;
import com.asyncapi.bindings.ros2.v0._1_0.channel.ROS2ChannelBinding;
import com.asyncapi.bindings.ros2.v0._1_0.message.ROS2MessageBinding;
import com.asyncapi.bindings.ros2.v0._1_0.operation.ROS2OperationBinding;
import com.asyncapi.bindings.ros2.v0._1_0.server.ROS2ServerBinding;
import com.asyncapi.bindings.ros2.v0._1_0.operation.ROS2OperationQoSDurability;
import com.asyncapi.bindings.ros2.v0._1_0.operation.ROS2OperationQoSHistory;
import com.asyncapi.bindings.ros2.v0._1_0.operation.ROS2OperationQoSLiveliness;
import com.asyncapi.bindings.ros2.v0._1_0.operation.ROS2OperationQoSPolicies;
import com.asyncapi.bindings.ros2.v0._1_0.operation.ROS2OperationQoSReliability;
import com.asyncapi.bindings.ros2.v0._1_0.operation.ROS2OperationRole;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;

@DisplayName("0.1.0")
public class ROS2V0_1_0Test {

    public static ROS2ChannelBinding channelBinding () {
        return new ROS2ChannelBinding();
    }

    public static ROS2MessageBinding messageBinding () {
        return new ROS2MessageBinding();
    }

    public static ROS2OperationBinding operationBinding () {
        return ROS2OperationBinding.builder()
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
                .build();
    }

    public static ROS2ServerBinding serverBinding () {
        return ROS2ServerBinding.builder()
                .rmwImplementation("rmw_fastrtps_cpp")
                .domainId(0)
                .build();
    }

    @Nested
    @DisplayName("channel")
    class ChannelTest extends BindingTest<ROS2ChannelBinding> {{
        super.binding                          = channelBinding();
        super.bindingTypeClass                 = ROS2ChannelBinding.class;
        super.pathToBindingJson                = "/bindings/default implementation/0.1.0/channel/binding.json";
        super.pathToExtendedBindingJson        = "/bindings/default implementation/0.1.0/channel/binding - extended.json";
        super.pathToWronglyExtendedBindingJson = "/bindings/default implementation/0.1.0/channel/binding - wrongly extended.json";
    }}

    @Nested
    @DisplayName("message")
    class Message extends BindingTest<ROS2MessageBinding> {{
        super.binding                          = messageBinding();
        super.bindingTypeClass                 = ROS2MessageBinding.class;
        super.pathToBindingJson                = "/bindings/default implementation/0.1.0/message/binding.json";
        super.pathToExtendedBindingJson        = "/bindings/default implementation/0.1.0/message/binding - extended.json";
        super.pathToWronglyExtendedBindingJson = "/bindings/default implementation/0.1.0/message/binding - wrongly extended.json";
    }}

    @Nested
    @DisplayName("operation")
    class Operation extends BindingTest<ROS2OperationBinding> {{
        super.binding                          = operationBinding();
        super.bindingTypeClass                 = ROS2OperationBinding.class;
        super.pathToBindingJson                = "/bindings/ros2/0.1.0/operation/binding.json";
        super.pathToExtendedBindingJson        = "/bindings/ros2/0.1.0/operation/binding - extended.json";
        super.pathToWronglyExtendedBindingJson = "/bindings/ros2/0.1.0/operation/binding - wrongly extended.json";
    }}

    @Nested
    @DisplayName("server")
    class Server extends BindingTest<ROS2ServerBinding> {{
        super.binding                          = serverBinding();
        super.bindingTypeClass                 = ROS2ServerBinding.class;
        super.pathToBindingJson                = "/bindings/ros2/0.1.0/server/binding.json";
        super.pathToExtendedBindingJson        = "/bindings/ros2/0.1.0/server/binding - extended.json";
        super.pathToWronglyExtendedBindingJson = "/bindings/ros2/0.1.0/server/binding - wrongly extended.json";
    }}

}
