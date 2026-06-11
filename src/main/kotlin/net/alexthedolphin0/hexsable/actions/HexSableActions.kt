package net.alexthedolphin0.hexsable.actions

import at.petrak.hexcasting.api.casting.ActionRegistryEntry
import at.petrak.hexcasting.api.casting.castables.Action.Companion.makeConstantOp
import at.petrak.hexcasting.api.casting.math.HexDir
import at.petrak.hexcasting.api.casting.math.HexPattern
import at.petrak.hexcasting.api.casting.math.HexPattern.Companion.fromAngles
import at.petrak.hexcasting.common.lib.hex.HexActions
import net.alexthedolphin0.hexsable.HexSable
import net.alexthedolphin0.hexsable.actions.spells.OpSubLevelImpulse
import net.alexthedolphin0.hexsable.actions.sublevel.OpEntitySubLevel
import net.alexthedolphin0.hexsable.actions.sublevel.OpSubLevelMass
import net.alexthedolphin0.hexsable.actions.sublevel.OpSubLevelMassCenter
import net.alexthedolphin0.hexsable.actions.sublevel.OpSubLevelOrientation
import net.alexthedolphin0.hexsable.actions.sublevel.OpSubLevelPosition
import net.alexthedolphin0.hexsable.actions.sublevel.OpSubLevelVelocity
import net.alexthedolphin0.hexsable.actions.sublevel.OpVec3SubLevel
import net.alexthedolphin0.hexsable.iota.QuaternionIota
import net.minecraft.core.Registry
import net.minecraft.resources.ResourceLocation

object HexSableActions {
    fun registerActions() {
        Registry.register(
            HexActions.REGISTRY,
            ResourceLocation.fromNamespaceAndPath(HexSable.ID,"const/quaternion/p"),
            ActionRegistryEntry(
                fromAngles("waqqqqqea", HexDir.SOUTH_EAST),
                makeConstantOp(QuaternionIota(1.0, 0.0, 0.0, 0.0))
            )
        )
        Registry.register(
            HexActions.REGISTRY,
            ResourceLocation.fromNamespaceAndPath(HexSable.ID,"const/quaternion/pi"),
            ActionRegistryEntry(
                fromAngles("waqqqqqeq", HexDir.SOUTH_EAST),
                makeConstantOp(QuaternionIota(0.0, 1.0, 0.0, 0.0))
            )
        )
        Registry.register(
            HexActions.REGISTRY,
            ResourceLocation.fromNamespaceAndPath(HexSable.ID,"const/quaternion/pj"),
            ActionRegistryEntry(
                fromAngles("waqqqqqee", HexDir.SOUTH_EAST),
                makeConstantOp(QuaternionIota(0.0, 0.0, 1.0, 0.0))
            )
        )
        Registry.register(
            HexActions.REGISTRY,
            ResourceLocation.fromNamespaceAndPath(HexSable.ID,"const/quaternion/pk"),
            ActionRegistryEntry(
                fromAngles("waqqqqqed", HexDir.SOUTH_EAST),
                makeConstantOp(QuaternionIota(0.0, 0.0, 0.0, 1.0))
            )
        )
        Registry.register(
            HexActions.REGISTRY,
            ResourceLocation.fromNamespaceAndPath(HexSable.ID,"const/quaternion/n"),
            ActionRegistryEntry(
                fromAngles("waeeeeeqa", HexDir.SOUTH_EAST),
                makeConstantOp(QuaternionIota(-1.0, 0.0, 0.0, 0.0))
            )
        )
        Registry.register(
            HexActions.REGISTRY,
            ResourceLocation.fromNamespaceAndPath(HexSable.ID,"const/quaternion/ni"),
            ActionRegistryEntry(
                fromAngles("waeeeeeqq", HexDir.SOUTH_EAST),
                makeConstantOp(QuaternionIota(0.0, -1.0, 0.0, 0.0))
            )
        )
        Registry.register(
            HexActions.REGISTRY,
            ResourceLocation.fromNamespaceAndPath(HexSable.ID,"const/quaternion/nj"),
            ActionRegistryEntry(
                fromAngles("waeeeeeqe", HexDir.SOUTH_EAST),
                makeConstantOp(QuaternionIota(0.0, 0.0, -1.0, 0.0))
            )
        )
        Registry.register(
            HexActions.REGISTRY,
            ResourceLocation.fromNamespaceAndPath(HexSable.ID,"const/quaternion/nk"),
            ActionRegistryEntry(
                fromAngles("waeeeeeqd", HexDir.SOUTH_EAST),
                makeConstantOp(QuaternionIota(0.0, 0.0, 0.0, -1.0))
            )
        )
        Registry.register(
            HexActions.REGISTRY,
            ResourceLocation.fromNamespaceAndPath(HexSable.ID,"get_entity_sublevel"),
            ActionRegistryEntry(
                fromAngles("edeeeede", HexDir.SOUTH_EAST),
                OpEntitySubLevel()
            )
        )
        Registry.register(
            HexActions.REGISTRY,
            ResourceLocation.fromNamespaceAndPath(HexSable.ID,"get_sublevel_position"),
            ActionRegistryEntry(
                fromAngles("waa", HexDir.EAST),
                OpSubLevelPosition()
            )
        )
        Registry.register(
            HexActions.REGISTRY,
            ResourceLocation.fromNamespaceAndPath(HexSable.ID,"get_sublevel_velocity"),
            ActionRegistryEntry(
                fromAngles("wwq", HexDir.EAST),
                OpSubLevelVelocity()
            )
        )
        Registry.register(
            HexActions.REGISTRY,
            ResourceLocation.fromNamespaceAndPath(HexSable.ID,"get_sublevel_orientation"),
            ActionRegistryEntry(
                fromAngles("wwa", HexDir.EAST),
                OpSubLevelOrientation()
            )
        )
        Registry.register(
            HexActions.REGISTRY,
            ResourceLocation.fromNamespaceAndPath(HexSable.ID,"sublevel_impulse"),
            ActionRegistryEntry(
                fromAngles("dweeewdew", HexDir.NORTH_WEST),
                OpSubLevelImpulse()
            )
        )
        Registry.register(
            HexActions.REGISTRY,
            ResourceLocation.fromNamespaceAndPath(HexSable.ID,"sublevel_mass_center"),
            ActionRegistryEntry(
                fromAngles("aaw", HexDir.EAST),
                OpSubLevelMassCenter()
            )
        )
        Registry.register(
            HexActions.REGISTRY,
            ResourceLocation.fromNamespaceAndPath(HexSable.ID, "sublevel_mass"),
            ActionRegistryEntry(
                HexPattern.Companion.fromAngles("awa", HexDir.EAST),
                OpSubLevelMass()
            )
        )
        Registry.register(
            HexActions.REGISTRY,
            ResourceLocation.fromNamespaceAndPath(HexSable.ID,"get_vec3_sublevel"),
            ActionRegistryEntry(
                fromAngles("qaqqqqaq", HexDir.SOUTH_WEST),
                OpVec3SubLevel()
            )
        )
    }
}