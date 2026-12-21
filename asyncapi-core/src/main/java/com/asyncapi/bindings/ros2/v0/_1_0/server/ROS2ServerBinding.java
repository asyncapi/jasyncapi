package com.asyncapi.bindings.ros2.v0._1_0.server;

import com.fasterxml.jackson.annotation.JsonClassDescription;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonPropertyDescription;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;
import org.jetbrains.annotations.Nullable;

/**
 * Describes ROS 2 server binding.
 * <p>
 * This object contains information about the server representation in ROS 2.
 * <p>
 * ROS 2 can use a vast variety of middleware implementations. DDS-based ROS 2 implementations are per default
 * decentralized with no central server, so the field host can be set to none. When using Zenoh, the host field
 * specifies the Zenoh Router IP address.
 *
 * @see <a href="https://github.com/asyncapi/bindings/tree/master/ros2#server-binding-object">ROS 2 server binding</a>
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
@JsonClassDescription("This object contains information about the server representation in ROS 2.")
public class ROS2ServerBinding extends com.asyncapi.bindings.ros2.ROS2ServerBinding {

    /**
     * Specifies the ROS 2 middleware implementation to be used.
     * <p>
     * Valid values include the different ROS 2 middleware vendors (RMW) like rmw_fastrtps_cpp (Fast DDS)
     * or rmw_zenoh_cpp (Zenoh). This determines the underlying middleware implementation that handles communication.
     */
    @Nullable
    @JsonProperty("rmwImplementation")
    @JsonPropertyDescription("Specifies the ROS 2 middleware implementation to be used. This determines the underlying middleware implementation that handles communication.")
    private String rmwImplementation;

    /**
     * All ROS 2 nodes use domain ID 0 by default.
     * <p>
     * To prevent interference between different groups of computers running ROS 2 on the same network,
     * a group can be set with a unique domain ID.
     */
    @Nullable
    @JsonProperty("domainId")
    @JsonPropertyDescription("All ROS 2 nodes use domain ID 0 by default. To prevent interference between different groups of computers running ROS 2 on the same network, a group can be set with a unique domain ID.")
    private Integer domainId;

    @Override
    public String getBindingVersion() {
        return "0.1.0";
    }

    @Override
    public void setBindingVersion(@Nullable String bindingVersion) {
        super.setBindingVersion("0.1.0");
    }

}
