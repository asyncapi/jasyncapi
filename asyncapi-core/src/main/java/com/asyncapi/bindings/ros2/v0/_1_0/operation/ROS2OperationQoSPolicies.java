package com.asyncapi.bindings.ros2.v0._1_0.operation;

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
 * Describes ROS 2 Quality of Service policies.
 * <p>
 * This object contains ROS 2 specific information about the Quality of Service policies.
 *
 * @see <a href="https://github.com/asyncapi/bindings/tree/master/ros2#QoSPolicyObject">ROS 2 Quality of Service Object</a>
 * @see <a href="https://docs.ros.org/en/jazzy/Concepts/Intermediate/About-Quality-of-Service-Settings.html#qos-policies">ROS 2 QoS</a>
 * @author vmartis
 * @version 0.1.0
 * @since 1.0.0-RC5
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode
@JsonClassDescription("This object contains ROS 2 specific information about the Quality of Service policies.")
public class ROS2OperationQoSPolicies {

    /**
     * One of best_effort or reliable.
     */
    @Nullable
    @JsonProperty("reliability")
    @JsonPropertyDescription("Specifies the communication guarantee model that determines whether message delivery confirmation between publisher and subscriber is required.")
    private ROS2OperationQoSReliability reliability;

    /**
     * One of keep_last, keep_all or unknown.
     */
    @Nullable
    @JsonProperty("history")
    @JsonPropertyDescription("Policy parameter that defines the maximum number of samples maintained in the middleware queue")
    private ROS2OperationQoSHistory history;

    /**
     * One of transient_local or volatile.
     */
    @Nullable
    @JsonProperty("durability")
    @JsonPropertyDescription("Persistence specification that determines message availability for late-joining subscribers")
    private ROS2OperationQoSDurability durability;

    /**
     * The maximum amount of time between the publishing and the reception of a message without the message being
     * considered stale or expired. -1 means infinite.
     */
    @Nullable
    @JsonProperty("lifespan")
    @JsonPropertyDescription("The maximum amount of time between the publishing and the reception of a message without the message being considered stale or expired. -1 means infinite.")
    private Integer lifespan;

    /**
     * The expected maximum amount of time between subsequent messages being published to a topic. -1 means infinite.
     */
    @Nullable
    @JsonProperty("deadline")
    @JsonPropertyDescription("The expected maximum amount of time between subsequent messages being published to a topic. -1 means infinite.")
    private Integer deadline;

    /**
     * One of automatic or manual.
     */
    @Nullable
    @JsonProperty("liveliness")
    @JsonPropertyDescription("Defines the mechanism by which the system monitors and determines the operational status of communication entities within the network.")
    private ROS2OperationQoSLiveliness liveliness;

    /**
     * The maximum period of time a publisher has to indicate that it is alive before the system considers it to have
     * lost liveliness. -1 means infinite.
     */
    @Nullable
    @JsonProperty("leaseDuration")
    @JsonPropertyDescription("The maximum period of time a publisher has to indicate that it is alive before the system considers it to have lost liveliness. -1 means infinite.")
    private Integer leaseDuration;

}
