package padej.soup.implement.features.draggables.watermark;

import padej.soup.api.system.font.FontRenderer;
import padej.soup.base.util.color.ColorUtil;

public class ClientNameComponent implements WatermarkComponent {
    private static final String CLIENT_NAME = "Sourced by 648k";

    @Override
    public float render(Object matrix, float x, float y, float height, FontRenderer font) {
        int baseColor = ColorUtil.getClientColor();
        font.drawWaveGradientString(matrix, "Sourced by 648k", x, y + 6.5F, ColorUtil.darker(baseColor), ColorUtil.lighter(baseColor));
        return font.getStringWidth("Sourced by 648k");
    }

    @Override
    public float getWidth(FontRenderer font, float height) {
        return font.getStringWidth("Sourced by 648k");
    }

    @Override
    public String getName() {
        return "Client Name";
    }
}

