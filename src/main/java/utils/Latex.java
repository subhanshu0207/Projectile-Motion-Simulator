package utils;

import org.scilab.forge.jlatexmath.TeXConstants;
import org.scilab.forge.jlatexmath.TeXFormula;
import org.scilab.forge.jlatexmath.TeXIcon;

import java.awt.*;

public class Latex {

    public static TeXIcon convertToTeXIcon(
            String latex,
            float fontSize
    ) {

        TeXFormula teXFormula = new TeXFormula(latex);

        return teXFormula.createTeXIcon(
                TeXConstants.STYLE_DISPLAY,
                fontSize
        );

    }

}
