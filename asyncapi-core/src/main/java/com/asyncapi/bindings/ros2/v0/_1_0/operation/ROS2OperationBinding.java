package com.asyncapi.bindings.ros2.v0._1_0.operation;

import com.fasterxml.jackson.annotation.JsonClassDescription;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonPropertyDescription;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/**
 * Describes ROS 2 operation binding.
 * <p>
 * This object contains information about the ROS 2 node.
 *
 * @see <a href="https://github.com/asyncapi/bindings/tree/master/ros2#operation-binding-object">ROS 2 operation binding</a>
 * @see <a href="https://docs.ros.org/en/rolling/index.html">ROS 2</a>
 * @author vmartis
 * @version 0.1.0
 * @since 1.0.0-RC5
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode(callSuper = true)
@JsonClassDescription("This object contains information about the ROS 2 node.")
public class ROS2OperationBinding extends com.asyncapi.bindings.ros2.ROS2OperationBinding {

    /**
     * Specifies the ROS 2 type of the node for this operation.
     * <p>
     * If the action is send, valid values for the role are: publisher, action_client, service_client.
     * <p>
     * If the action is receive, valid values for the role are: subscriber, action_server, service_server.
     * <p>
     * This defines how the node will interact with the associated topic, service or action.
     */
    @NotNull
    @Builder.Default
    @jakarta.validation.constraints.NotNull
    @JsonProperty(value = "role", required = true)
    @JsonPropertyDescription("Specifies the ROS 2 type of the node for this operation.")
    private ROS2OperationRole role = ROS2OperationRole.PUBLISHER;

    /**
     * The name of the ROS 2 node that implements this operation.
     */
    @NotNull
    @Builder.Default
    @jakarta.validation.constraints.NotNull
    @JsonProperty(value = "node", required = true)
    @JsonPropertyDescription("The name of the ROS 2 node that implements this operation.")
    private String node = "";

    /**
     * Quality of Service (QoS) for the topic.
     */
    @Nullable
    @JsonProperty("qosPolicies")
    @JsonPropertyDescription("Quality of Service (QoS) for the topic.")
    private ROS2OperationQoSPolicies qosPolicies;

    @Override
    public String getBindingVersion() {
        return "0.1.0";
    }

    @Override
    public void setBindingVersion(@Nullable String bindingVersion) {
        super.setBindingVersion("0.1.0");
    }

}
