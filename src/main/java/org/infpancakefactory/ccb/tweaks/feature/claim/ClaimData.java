package org.infpancakefactory.ccb.tweaks.feature.claim;
//? < 1.21.11 {
import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.core.BlockPos;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.Vec3i;
import net.minecraft.core.registries.Registries;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.NbtOps;
import net.minecraft.nbt.Tag;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.dimension.DimensionType;
import org.infpancakefactory.ccb.api.general.resource.resourcelocation.CCBAPIResourceLocation;
import org.jetbrains.annotations.Nullable;

import java.util.LinkedHashSet;

public class ClaimData {
    public ClaimData(String s, String dim, Long rangeStartX, Long rangeStartY, Long rangeStartZ, Long rangeOffsetX, Long rangeOffsetY, Long rangeOffsetZ) {
        claimName = s;
        dimension = ResourceKey.create(Registries.DIMENSION_TYPE, CCBAPIResourceLocation.parse(dim));
        rangeStart = BlockPos.containing(rangeStartX, rangeStartY, rangeStartZ);
        offset = BlockPos.containing(rangeOffsetX, rangeOffsetY, rangeOffsetZ);
    }

    public static final Codec<ClaimData> CODEC = RecordCodecBuilder.create((RecordCodecBuilder.Instance<ClaimData> instance) -> // Given an instance
            instance.group(
                    Codec.STRING.fieldOf("name").forGetter(ClaimData::claimName),
                    Codec.STRING.fieldOf("dimension").forGetter(ClaimData::dimensionStr),
                    Codec.LONG.fieldOf("rangeStartX").forGetter(ClaimData::rangeStartX),
                    Codec.LONG.fieldOf("rangeStartY").forGetter(ClaimData::rangeStartY),
                    Codec.LONG.fieldOf("rangeStartZ").forGetter(ClaimData::rangeStartZ),
                    Codec.LONG.fieldOf("rangeOffsetX").forGetter(ClaimData::rangeOffsetX),
                    Codec.LONG.fieldOf("rangeOffsetY").forGetter(ClaimData::rangeOffsetY),
                    Codec.LONG.fieldOf("rangeOffsetZ").forGetter(ClaimData::rangeOffsetZ)
            ).apply(instance, ClaimData::new)
    ); // Define how to create the object);

    public PermissionValueManager mainManager = PermissionValueManager.ofDefault();

    public boolean enablePlayerPermission = true;
    public LinkedHashSet<PermissionValueManager> playerManagers = new LinkedHashSet<>();

    public LinkedHashSet<SubClaim> sub = new LinkedHashSet<>();

    String claimName;
    public String claimName() { return claimName; }
    ResourceKey<DimensionType> dimension;
    public ResourceLocation dimension() { return dimension.registry();}
    public String dimensionStr() { return dimension().toString(); }
    BlockPos rangeStart;
    public BlockPos rangeStart() { return rangeStart; }
    public long rangeStartX() { return rangeStart().getX(); }
    public long rangeStartY() { return rangeStart().getY(); }
    public long rangeStartZ() { return rangeStart().getZ(); }
    Vec3i offset;
    public Vec3i rangeOffset() { return offset; }
    public long rangeOffsetX() { return rangeOffset().getX(); }
    public long rangeOffsetY() { return rangeOffset().getY(); }
    public long rangeOffsetZ() { return rangeOffset().getZ(); }

    public static class SubClaim extends ClaimData {
        public SubClaim(String s, String dim, Long rangeStartX, Long rangeStartY, Long rangeStartZ, Long rangeOffsetX, Long rangeOffsetY, Long rangeOffsetZ) {
            super(s, dim, rangeStartX, rangeStartY, rangeStartZ, rangeOffsetX, rangeOffsetY, rangeOffsetZ);
        }
    }

    public @Nullable Tag save(HolderLookup.Provider levelRegistryAccess) {
        try {
            return CODEC.encode(
                    this,
                    //? >= 1.20.5
                    levelRegistryAccess.createSerializationContext(NbtOps.INSTANCE),
                    //? <1.20.5
                    //NbtOps.INSTANCE,
                    new CompoundTag()
            ).getOrThrow(
                    //? < 1.20.5 {
                    /*true,
                    x -> {}
                    *///? }
            );
        } catch (Exception ignore) {
            return null;
        }
    }

    public static class PermissionValueManager {
        public static PermissionValueManager ofDefault() {
            var pl = new PermissionValueManager();
            return pl;
        }

        public static class PermissionValue {
            public String name;
            public int status;

            public PermissionValue(String name, int status) {
                this.name = name;
                this.status = status;
            }
        }
    }
//
//    public void test() {
//        BlockPos blockpos = this.getBlockPos();
//        int i = 80;
//        BlockPos blockpos1 = new BlockPos(blockpos.getX() - 80, this.level.getMinBuildHeight(), blockpos.getZ() - 80);
//        BlockPos blockpos2 = new BlockPos(blockpos.getX() + 80, this.level.getMaxBuildHeight() - 1, blockpos.getZ() + 80);
//        Stream<BlockPos> stream = this.getRelatedCorners(blockpos1, blockpos2);
//        return calculateEnclosingBoundingBox(blockpos, stream)
//                .filter(
//                        p_155790_ -> {
//                            int j = p_155790_.maxX() - p_155790_.minX();
//                            int k = p_155790_.maxY() - p_155790_.minY();
//                            int l = p_155790_.maxZ() - p_155790_.minZ();
//                            if (j > 1 && k > 1 && l > 1) {
//                                this.structurePos = new BlockPos(
//                                        p_155790_.minX() - blockpos.getX() + 1, p_155790_.minY() - blockpos.getY() + 1, p_155790_.minZ() - blockpos.getZ() + 1
//                                );
//                                this.structureSize = new Vec3i(j - 1, k - 1, l - 1);
//                                this.setChanged();
//                                BlockState blockstate = this.level.getBlockState(blockpos);
//                                this.level.sendBlockUpdated(blockpos, blockstate, blockstate, 3);
//                                return true;
//                            } else {
//                                return false;
//                            }
//                        }
//                )
//                .isPresent();
//    }
}
//? }