package com.asyncapi.bindings.ros2.v0._1_0.message;

import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;
import org.jetbrains.annotations.Nullable;

/**
 * This class MUST NOT contain any properties. Its name is reserved for future use.
 * <p>
 * Describes ROS 2 message binding.
 *
 * @see <a href="https://github.com/asyncapi/bindings/tree/master/ros2#message-binding-object">ROS 2 message binding</a>
 * @see <a href="https://docs.ros.org/en/rolling/index.html">ROS 2</a>
 * @author vmartis
 * @version 0.1.0
 * @since 1.0.0-RC5
 */
@Data
@NoArgsConstructor
@EqualsAndHashCode(callSuper = true)
public class ROS2MessageBinding extends com.asyncapi.bindings.ros2.ROS2MessageBinding {

    @Override
    public String getBindingVersion() {
        return "0.1.0";
    }

    @Override
    public void setBindingVersion(@Nullable String bindingVersion) {
        super.setBindingVersion("0.1.0");
    }

}
