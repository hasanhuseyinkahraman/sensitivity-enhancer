package lostagent.sensitivityenhancer;

import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;
import net.minecraft.client.gui.components.EditBox;
import net.minecraft.client.gui.components.StringWidget;

public class SensitivityScreen extends Screen {
    private final Screen parent;
    private EditBox cmBox;
    private EditBox cpiBox;
    private StringWidget message;
    public SensitivityScreen(Screen parent) {
        super(Component.literal("Sensitivity"));
        this.parent = parent;
    }

    @Override
    protected void init() {
        
        // DPI Input
        this.cpiBox = new EditBox(this.font, (this.width - 200) / 2, 40, 200, 20, Component.literal("DPI"));
        this.cpiBox.setValue(String.valueOf( SensitivitySettings.cpi ));
        this.addRenderableWidget(this.cpiBox);
        // DPI Label
        this.addRenderableWidget(new StringWidget((this.width - 200) / 2, 20, 200, 20, Component.literal("DPI"), this.font));
        

        // cm/360 Input
        this.cmBox = new EditBox(this.font, (this.width - 200) / 2, 90, 200, 20, Component.literal("cm/360"));
        this.cmBox.setValue(String.valueOf( SensitivitySettings.cmper360 ));
        this.addRenderableWidget(this.cmBox);
        
        // cm/360 Label
        this.addRenderableWidget(new StringWidget((this.width - 200) / 2, 70, 200, 20, Component.literal("cm/360"), this.font));
        
        // Error Text
        this.message = new StringWidget((this.width - 200) / 2, this.height - 60, 200, 20, Component.literal(""), this.font);
        // Render Error Text (empty initially)
        this.addRenderableWidget(this.message);

        this.addRenderableWidget(Button.builder(Component.literal("Bitti"), button -> {
            try {

                double cm = Double.parseDouble(this.cmBox.getValue().replace(",", "."));
                int cpi = Integer.parseInt(this.cpiBox.getValue());
                if (cm <= 0 || cpi <= 0){
                    this.message.setMessage(Component.literal("DPI ve cm/360 sıfırdan büyük olmalı."));
                    return;
                }
                SensitivitySettings.cmper360 = cm;
                SensitivitySettings.cpi = cpi;


                SensitivitySettings.save();
                IO.println("Settings saved.");
                this.onClose(); 
            }

            catch (NumberFormatException e) {
                IO.println("Error saving settings.");
                this.message.setMessage(Component.literal("Ayarları kaydederken hata! Değerlerinizi kontrol ediniz."));
            }
            
        }).bounds((this.width - 200) / 2, this.height - 40, 200, 20).build());
    }

    @Override
    public void onClose() {
        this.minecraft.gui.setScreen(this.parent);
    }
}