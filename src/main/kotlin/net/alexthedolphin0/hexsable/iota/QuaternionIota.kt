package net.alexthedolphin0.hexsable.iota

import at.petrak.hexcasting.api.casting.iota.DoubleIota
import at.petrak.hexcasting.api.casting.iota.Iota
import at.petrak.hexcasting.api.casting.iota.IotaType
import com.mojang.serialization.Codec
import com.mojang.serialization.MapCodec
import com.mojang.serialization.codecs.RecordCodecBuilder
import net.minecraft.ChatFormatting
import net.minecraft.network.RegistryFriendlyByteBuf
import net.minecraft.network.chat.Component
import net.minecraft.network.codec.ByteBufCodecs
import net.minecraft.network.codec.StreamCodec
import org.joml.Quaterniond
import org.joml.Quaterniondc
import java.util.function.Function
import java.util.function.Supplier

class QuaternionIota(val quaternion: Quaterniondc) : Iota(Supplier { TYPE }) {
    constructor(w: Double, x: Double, y: Double, z: Double) : this(Quaterniond(x, y, z, w))
    val w: Double
        get() = quaternion.w()
    val x: Double
        get() = quaternion.x()
    val y: Double
        get() = quaternion.y()
    val z: Double
        get() = quaternion.z()

    override fun isTruthy(): Boolean {
        return quaternion.w() == 0.0 && quaternion.x() == 0.0 && quaternion.y() == 0.0 && quaternion.z() == 0.0
    }

    override fun toleratesOther(iota: Iota?): Boolean {
        return this == iota
    }

    override fun display(): Component {
        val xSign = if (quaternion.x() < 0) "" else "+"
        val ySign = if (quaternion.y() < 0) "" else "+"
        val zSign = if (quaternion.z() < 0) "" else "+"
        return Component.literal(String.format("%.2f%s%.2fi%s%.2fj%s%.2fk",
            quaternion.w(),
            xSign,
            quaternion.x(),
            ySign,
            quaternion.y(),
            zSign,
            quaternion.z())
        ).withColor(TYPE.color())
    }

    override fun hashCode(): Int {
        return quaternion.hashCode()
    }

    companion object {
        val CODEC: Codec<QuaternionIota?> =
            RecordCodecBuilder.create<QuaternionIota?>(Function { instance: RecordCodecBuilder.Instance<QuaternionIota?>? ->
                instance!!.group(
                    Codec.DOUBLE.fieldOf("w").forGetter<QuaternionIota?> { obj: QuaternionIota? -> obj!!.w },
                    Codec.DOUBLE.fieldOf("x").forGetter<QuaternionIota?>( { obj: QuaternionIota? -> obj!!.x }),
                    Codec.DOUBLE.fieldOf("y").forGetter<QuaternionIota?>( { obj: QuaternionIota? -> obj!!.y }),
                    Codec.DOUBLE.fieldOf("z").forGetter<QuaternionIota?>( { obj: QuaternionIota? -> obj!!.z })
                ).apply<QuaternionIota?>(
                    instance,
                    { w: Double?, x: Double?, y: Double?, z: Double? -> QuaternionIota(w!!, x!!, y!!, z!!) })
            })

        val STREAM_CODEC: StreamCodec<RegistryFriendlyByteBuf?, QuaternionIota?> =
            ByteBufCodecs.fromCodec<QuaternionIota?>(
                CODEC
            ).cast<RegistryFriendlyByteBuf?>()

        var TYPE: IotaType<QuaternionIota?> = object : IotaType<QuaternionIota?>() {
            override fun codec(): MapCodec<QuaternionIota?>? {
                return CODEC.fieldOf("quaternion")
            }

            override fun streamCodec(): StreamCodec<RegistryFriendlyByteBuf?, QuaternionIota?> {
                return STREAM_CODEC
            }

            override fun color(): Int {
                return ChatFormatting.LIGHT_PURPLE.color!!
            }
        }
    }

    override fun equals(other: Any?): Boolean {
        if (this === other) return true
        if (javaClass != other?.javaClass) return false
        //if (!super.equals(other)) return false

        other as QuaternionIota

        if (quaternion != other.quaternion) return false
        if (w != other.w) return false
        if (x != other.x) return false
        if (y != other.y) return false
        if (z != other.z) return false

        return true
    }
}