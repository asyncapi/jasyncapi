package com.asyncapi.bindings.ros2.v0._1_0.operation;

import com.fasterxml.jackson.annotation.JsonClassDescription;
import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * Describes ROS 2 type of the node for operation.
 *
 * @see <a href="https://github.com/asyncapi/bindings/tree/master/ros2#operation-binding-object">ROS 2 operation binding</a>
 * @see <a href="https://docs.ros.org/en/rolling/index.html">ROS 2</a>
 * @author vmartis
 * @version 0.1.0
 * @since 1.0.0-RC5
 */
@JsonClassDescription("Describes ROS 2 type of the node for operation.")
public enum ROS2OperationRole {

    @JsonProperty("publisher")
    PUBLISHER,

    @JsonProperty("action_client")
    ACTION_CLIENT,

    @JsonProperty("service_client")
    SERVICE_CLIENT,

    @JsonProperty("subscriber")
    SUBSCRIBER,

    @JsonProperty("action_server")
    ACTION_SERVER,

    @JsonProperty("service_server")
    SERVICE_SERVER

}
