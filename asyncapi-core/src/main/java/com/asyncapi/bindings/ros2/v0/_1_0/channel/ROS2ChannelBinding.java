package com.asyncapi.bindings.ros2.v0._1_0.channel;

import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;
import org.jetbrains.annotations.Nullable;

/**
 * This class MUST NOT contain any properties. Its name is reserved for future use.
 * <p>
 * Describes ROS 2 channel binding.
 *
 * @see <a href="https://github.com/asyncapi/bindings/tree/master/ros2#channel-binding-object">ROS 2 channel binding</a>
 * @see <a href="https://docs.ros.org/en/rolling/index.html">ROS 2</a>
 * @author vmartis
 * @version 0.1.0
 * @since 1.0.0-RC5
 */
@Data
@NoArgsConstructor
@EqualsAndHashCode(callSuper = true)
public class ROS2ChannelBinding extends com.asyncapi.bindings.ros2.ROS2ChannelBinding {

    @Override
    public String getBindingVersion() {
        return "0.1.0";
    }

    @Override
    public void setBindingVersion(@Nullable String bindingVersion) {
        super.setBindingVersion("0.1.0");
    }

}
