package org.infpancakefactory.ccb.tweaks.world;

import net.minecraft.core.HolderLookup;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.saveddata.SavedData;
//? < 1.21.11 {
import org.infpancakefactory.ccb.tweaks.feature.claim.ClaimData;

import java.util.Stack;

public class ModSavedData extends SavedData {
    Stack<ClaimData> data = new Stack<>();
    //? >= 1.20.5 && < 1.21.5 {
    @Override
    public CompoundTag save(CompoundTag tag, HolderLookup.Provider registries) {
        //tag.put("counter", this.data);
        //new ItemStack().saveOptional();
        return tag;
    }
    //? }

    // 3. 提供加载数据的静态方法（从硬盘读取时调用）
    public static ModSavedData load(CompoundTag tag) {
        ModSavedData data = new ModSavedData();

        //data.counter = tag.getInt("counter");
        //data.message = tag.getString("message");
        return data;
    }

    //? < 1.20.5 {
    /*@Override
    public CompoundTag save(CompoundTag compoundTag) {
        return null;
    }
    *///? }
}
//? }