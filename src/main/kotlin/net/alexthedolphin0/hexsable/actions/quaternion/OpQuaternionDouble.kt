package net.alexthedolphin0.hexsable.actions.quaternion

import at.petrak.hexcasting.api.casting.castables.ConstMediaAction
import at.petrak.hexcasting.api.casting.eval.CastingEnvironment
import at.petrak.hexcasting.api.casting.iota.DoubleIota
import at.petrak.hexcasting.api.casting.iota.Iota
import at.petrak.hexcasting.api.casting.iota.Vec3Iota
import net.alexthedolphin0.hexsable.actions.getQuaternion
import net.minecraft.world.phys.Vec3
import org.joml.AxisAngle4d
import org.joml.Quaterniond
import thedarkcolour.kotlinforforge.neoforge.forge.vectorutil.v3d.times

class OpQuaternionDouble(val component: QuaternionComponent) : ConstMediaAction {
    override val argc = 1
    override fun execute(
        args: List<Iota>,
        env: CastingEnvironment
    ): List<Iota> {
        val quaternion = args.getQuaternion(0,argc)
        return listOf(DoubleIota(when (component) {
            QuaternionComponent.W -> quaternion.w()
            QuaternionComponent.X -> quaternion.x()
            QuaternionComponent.Y -> quaternion.y()
            QuaternionComponent.Z -> quaternion.z()
        }))
    }
    companion object {
        enum class QuaternionComponent {
            W,
            X,
            Y,
            Z
        }
    }
}