

package org.infpancakefactory.ccb.tweaks.mixin.modcompat.iris;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.llamalad7.mixinextras.sugar.Local;
import com.mojang.blaze3d.vertex.VertexConsumer;
import me.fallenbreath.conditionalmixin.api.annotation.Condition;
import me.fallenbreath.conditionalmixin.api.annotation.Restriction;
import net.minecraft.client.renderer.debug.ChunkBorderRenderer;
//? neoforge {
/*import net.neoforged.fml.ModList;
import net.neoforged.neoforgespi.language.IModInfo;
*///? } legacyforge {
import net.minecraftforge.fml.ModList;
import net.minecraftforge.forgespi.language.IModInfo;
//? }
//? >= 1.20.1
//import org.joml.Matrix4f;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Slice;

import java.util.Objects;
import java.util.Optional;// IN IRIS 0.7, FIX CHUNK BORDER BUG

@Restriction(
    require = {
            @Condition(type = Condition.Type.MOD, value = "iris"),
            @Condition(type = Condition.Type.MOD, value = "oculus")
    }
    , conflict = {
            @Condition(type = Condition.Type.MOD, value = "minecraft", versionPredicates = {"<=1.19.3",">=1.21"})
    }
)
@Mixin(ChunkBorderRenderer.class)
public class MixinChunkBorderRenderer {
    //? if >=1.19.3 && <1.21 {
    /*private VertexConsumer fakeConsumer = new VertexConsumer() {
        @Override
        public VertexConsumer addVertex(float x, float y, float z) {
            return this;
        }

        @Override
        public VertexConsumer setColor(int red, int green, int blue, int alpha) {
            return this;
        }

        @Override
        public VertexConsumer setUv(float u, float v) {
            return this;
        }

        @Override
        public VertexConsumer setUv1(int u, int v) {
            return this;
        }

        @Override
        public VertexConsumer setUv2(int u, int v) {
            return this;
        }

        @Override
        public VertexConsumer setNormal(float normalX, float normalY, float normalZ) {
            return this;
        }
    };

    //AtomicReference<IModInfo> mod;
    private static boolean first = false;
    private static boolean enabled = false;

    @WrapOperation(
            method = "render",
            at = @At(value = "INVOKE", target = "Lcom/mojang/blaze3d/vertex/VertexConsumer;addVertex(Lorg/joml/Matrix4f;FFF)Lcom/mojang/blaze3d/vertex/VertexConsumer;"),
            slice = @Slice(
                    from = @At(value = "INVOKE", target = "Lcom/mojang/blaze3d/vertex/PoseStack$Pose;pose()Lorg/joml/Matrix4f;"),
                    to = @At(value = "FIELD", target = "Lnet/minecraft/client/renderer/debug/ChunkBorderRenderer;CELL_BORDER:I", ordinal = 0)
            ), require = 0
    )
    private VertexConsumer ccbTweaks$isCameraChunk(VertexConsumer instance, Matrix4f pose, float x, float y, float z, Operation<VertexConsumer> original, @Local(ordinal = 0) int k, @Local(ordinal = 1) int l) {
        if (!first){
            final Optional<IModInfo> info = ModList.get().getMods().stream()
                .filter(info1 -> info1.getModId().equals("iris"))
                .findFirst();
            final Optional<IModInfo> info2 = ModList.get().getMods().stream()
                    .filter(info1 -> info1.getModId().equals("embeddium"))
                    .findFirst();

            info.ifPresent(info1 -> {
                if (info1.getVersion().getMajorVersion() == 1 && info1.getVersion().getMinorVersion() == 7) {
                    //mod.set(info);
                    enabled = true;
                }
            });
            info2.ifPresent(info1 -> {
                if (Objects.equals(info1.getDisplayName(), "Celeritas")) {
                    //mod.set(info);
                    enabled = true;
                }
            });
            first = true;
        }

        if (enabled) {
            if (!((k == 0 || k == 16) && (l == 0 || l == 16))) {
                return instance.addVertex(pose, x, y, z);
            } else {
                return fakeConsumer;
            }
        }
        return original.call(instance, pose, x, y, z);
    }

    @WrapOperation(
            method = "render",
            at = @At(value = "INVOKE", target = "Lcom/mojang/blaze3d/vertex/VertexConsumer;addVertex(Lorg/joml/Matrix4f;FFF)Lcom/mojang/blaze3d/vertex/VertexConsumer;"),
            slice = @Slice(
                    from = @At(value = "INVOKE", target = "Lnet/minecraft/client/multiplayer/ClientLevel;getMinBuildHeight()I", ordinal = 1),
                    to = @At(value = "INVOKE", target = "Lnet/minecraft/client/renderer/MultiBufferSource;getBuffer(Lnet/minecraft/client/renderer/RenderType;)Lcom/mojang/blaze3d/vertex/VertexConsumer;", ordinal = 1)
            ), require = 0
    )
    private VertexConsumer ccbTweaks$isSubChunkBorder(VertexConsumer instance, Matrix4f pose, float x, float y, float z, Operation<VertexConsumer> original, @Local(ordinal = 0) int k) {
        if (enabled) {
            if (k % 16 != 0) {
                return instance.addVertex(pose, x, y, z);
            } else {
                return fakeConsumer;
            }
        }
        return original.call(instance, pose, x, y, z);
    }
    *///? }
}