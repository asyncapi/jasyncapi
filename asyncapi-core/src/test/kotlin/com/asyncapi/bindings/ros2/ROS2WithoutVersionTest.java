package com.asyncapi.bindings.ros2;

import com.asyncapi.bindings.BindingTest;
import com.asyncapi.bindings.ros2.v0._1_0.channel.ROS2ChannelBinding;
import com.asyncapi.bindings.ros2.v0._1_0.message.ROS2MessageBinding;
import com.asyncapi.bindings.ros2.v0._1_0.operation.ROS2OperationBinding;
import com.asyncapi.bindings.ros2.v0._1_0.server.ROS2ServerBinding;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;

@DisplayName("without version")
public class ROS2WithoutVersionTest {

    @Nested
    @DisplayName("channel")
    class ChannelTest extends BindingTest<ROS2ChannelBinding> {{
        super.binding                          = ROS2V0_1_0Test.channelBinding();
        super.bindingTypeClass                 = ROS2ChannelBinding.class;
        super.pathToBindingJson                = "/bindings/default implementation/without version/channel/binding.json";
        super.pathToExtendedBindingJson        = "/bindings/default implementation/without version/channel/binding - extended.json";
        super.pathToWronglyExtendedBindingJson = "/bindings/default implementation/without version/channel/binding - wrongly extended.json";
    }}

    @Nested
    @DisplayName("message")
    class Message extends BindingTest<ROS2MessageBinding> {{
        super.binding                          = ROS2V0_1_0Test.messageBinding();
        super.bindingTypeClass                 = ROS2MessageBinding.class;
        super.pathToBindingJson                = "/bindings/default implementation/without version/message/binding.json";
        super.pathToExtendedBindingJson        = "/bindings/default implementation/without version/message/binding - extended.json";
        super.pathToWronglyExtendedBindingJson = "/bindings/default implementation/without version/message/binding - wrongly extended.json";
    }}

    @Nested
    @DisplayName("operation")
    class Operation extends BindingTest<ROS2OperationBinding> {{
        super.binding                          = ROS2V0_1_0Test.operationBinding();
        super.bindingTypeClass                 = ROS2OperationBinding.class;
        super.pathToBindingJson                = "/bindings/ros2/without version/operation/binding.json";
        super.pathToExtendedBindingJson        = "/bindings/ros2/without version/operation/binding - extended.json";
        super.pathToWronglyExtendedBindingJson = "/bindings/ros2/without version/operation/binding - wrongly extended.json";
    }}

    @Nested
    @DisplayName("server")
    class Server extends BindingTest<ROS2ServerBinding> {{
        super.binding                          = ROS2V0_1_0Test.serverBinding();
        super.bindingTypeClass                 = ROS2ServerBinding.class;
        super.pathToBindingJson                = "/bindings/ros2/without version/server/binding.json";
        super.pathToExtendedBindingJson        = "/bindings/ros2/without version/server/binding - extended.json";
        super.pathToWronglyExtendedBindingJson = "/bindings/ros2/without version/server/binding - wrongly extended.json";
    }}

}
