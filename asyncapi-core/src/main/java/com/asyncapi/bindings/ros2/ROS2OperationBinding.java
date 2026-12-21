package com.asyncapi.bindings.ros2;

import com.asyncapi.bindings.OperationBinding;
import com.fasterxml.jackson.annotation.JsonSubTypes;
import com.fasterxml.jackson.annotation.JsonTypeInfo;
import lombok.EqualsAndHashCode;

/**
 * Describes ROS 2 operation binding.
 *
 * @see <a href="https://github.com/asyncapi/bindings/tree/master/ros2#operation-binding-object">ROS 2 operation binding</a>
 * @see <a href="https://docs.ros.org/en/rolling/index.html">ROS 2</a>
 * @author vmartis
 * @since 1.0.0-RC5
 */
@JsonTypeInfo(
        use = JsonTypeInfo.Id.NAME,
        include = JsonTypeInfo.As.EXISTING_PROPERTY,
        defaultImpl = com.asyncapi.bindings.ros2.v0._1_0.operation.ROS2OperationBinding.class,
        property = "bindingVersion",
        visible = true
)
@JsonSubTypes({
        @JsonSubTypes.Type(value = com.asyncapi.bindings.ros2.v0._1_0.operation.ROS2OperationBinding.class, names = {
                "0.1.0",
                "latest"
        }),
})
@EqualsAndHashCode(callSuper = true)
public abstract class ROS2OperationBinding extends OperationBinding {
}
