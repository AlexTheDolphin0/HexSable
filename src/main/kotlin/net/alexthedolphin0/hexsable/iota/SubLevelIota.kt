package net.alexthedolphin0.hexsable.iota

import at.petrak.hexcasting.api.casting.iota.Iota
import at.petrak.hexcasting.api.casting.iota.IotaType
import com.mojang.serialization.MapCodec
import net.minecraft.network.RegistryFriendlyByteBuf
import net.minecraft.network.chat.Component
import net.minecraft.network.codec.StreamCodec
import com.mojang.serialization.Codec
import com.samsthenerd.inline.Inline
import com.samsthenerd.inline.api.client.renderers.InlineEntityRenderer
import com.samsthenerd.inline.api.data.EntityInlineData
import dev.ryanhcode.sable.api.sublevel.ServerSubLevelContainer
import dev.ryanhcode.sable.api.sublevel.SubLevelContainer
import dev.ryanhcode.sable.neoforge.gametest.SableTestHelper
import dev.ryanhcode.sable.sublevel.ClientSubLevel
import dev.ryanhcode.sable.sublevel.ServerSubLevel
import dev.ryanhcode.sable.sublevel.SubLevel
import dev.ryanhcode.sable.sublevel.storage.holding.GlobalSavedSubLevelPointer
import dev.ryanhcode.sable.util.SableDistUtil
import net.minecraft.ChatFormatting
import net.minecraft.core.BlockPos
import net.minecraft.core.UUIDUtil
import net.minecraft.server.level.ServerLevel
import net.minecraft.world.entity.item.ItemEntity
import net.minecraft.world.item.AirItem
import net.minecraft.world.level.Level
import net.minecraft.world.level.block.StemBlock
import java.util.UUID
import java.util.function.Function
import java.util.function.Supplier

class SubLevelIota(val subLevelId: UUID) : Iota(Supplier { TYPE } ) {

    public fun getSubLevel(level: Level): SubLevel? {
        return SubLevelContainer.getContainer(level)?.getSubLevel(subLevelId)
    }

    public fun getClientSubLevel(): ClientSubLevel? {
        return SubLevelContainer.getContainer(SableDistUtil.getClientLevel())?.getSubLevel(subLevelId) as ClientSubLevel?
    }

    override fun isTruthy(): Boolean {
        return true
    }

    override fun toleratesOther(iota: Iota?): Boolean {
        return this == iota
    }

    override fun display(): Component {
        return display(getClientSubLevel())
    }

    override fun hashCode(): Int {
        return subLevelId.hashCode()
    }
    companion object {
        val CODEC: MapCodec<SubLevelIota?> =
            UUIDUtil.CODEC.xmap(::SubLevelIota, SubLevelIota::subLevelId).fieldOf("id")
        val STREAM_CODEC: StreamCodec<RegistryFriendlyByteBuf, SubLevelIota?> =
            UUIDUtil.STREAM_CODEC.map(::SubLevelIota, SubLevelIota::subLevelId).mapStream( { buf -> buf } )

        val TYPE : IotaType<SubLevelIota> = object : IotaType<SubLevelIota>() {
            override fun codec(): MapCodec<SubLevelIota?> {
                return CODEC
            }

            override fun streamCodec(): StreamCodec<RegistryFriendlyByteBuf, SubLevelIota?> {
                return STREAM_CODEC
            }

            override fun color(): Int {
                return ChatFormatting.GOLD.color!!
            }
        }
        fun display(level: ClientSubLevel?): Component {
            if (level == null) return Component.literal("[item:barrier] Unknown Sublevel")
                .withStyle(ChatFormatting.RED)
            // TODO(Implement lang)
            val centerBlock = level.plot.embeddedLevelAccessor.getBlockState(BlockPos(0,0,0))
            val centerBlockItem = centerBlock.block.asItem()
            val ret = Component.empty()
            //sorry for the atrocious null handling
            if (centerBlockItem!=null && centerBlockItem !is AirItem) ret.append(Component.literal(
                String.format("[item:%s] ",centerBlockItem.toString())))
            if (level.name!=null) ret.append(Component.literal(level.name + ": "))
            ret.append(Component.literal(level.uniqueId.toString()))
            return ret.withColor(TYPE.color())

        }
    }

    override fun equals(o: Any?): Boolean {
        if (this === o) return true
        if (javaClass != o?.javaClass) return false
        //if (!super.equals(o)) return false

        o as SubLevelIota

        return subLevelId == o.subLevelId
    }
}