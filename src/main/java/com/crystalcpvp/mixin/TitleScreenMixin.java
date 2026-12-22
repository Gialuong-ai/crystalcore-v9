package com.crystalcpvp.mixin;

import com.crystalcpvp.CrystalCpvp;
import com.crystalcpvp.gui.ClickGuiScreen;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.screen.TitleScreen;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.text.Text;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/**
 * Them nut mo ClickGuiScreen truc tiep tren TitleScreen (menu game).
 * TODO 1.21.x: doi chieu addDrawableChild / Screen signature neu mapping thay doi.
 */
@Mixin(TitleScreen.class)
public abstract class TitleScreenMixin extends Screen {

    protected TitleScreenMixin(Text title) {
        super(title);
    }

    @Inject(method = "init", at = @At("TAIL"))
    private void crystalcpvp$addClientButton(CallbackInfo ci) {
        int x = this.width - 116;
        int y = 6;
        this.addDrawableChild(
                ButtonWidget.builder(Text.literal(CrystalCpvp.CLIENT_NAME), btn -> {
                    if (this.client != null) {
                        this.client.setScreen(new ClickGuiScreen());
                    }
                }).dimensions(x, y, 110, 20).build()
        );
    }
}
