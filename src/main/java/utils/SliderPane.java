package utils;

import javax.swing.*;
import javax.swing.event.ChangeEvent;
import javax.swing.event.ChangeListener;
import javax.swing.plaf.basic.BasicSliderUI;
import java.awt.*;

public class SliderPane extends JPanel {

    private final JLabel label, unit, valueLabel;
    private final Slider slider;
    private final double scale;

    public SliderPane(
            Dimension dimension,
            Color bg, Color labelFontCol, Color valueFontCol, Color unitFontCol, Color thumbColor, Color trackColor,
            String fontName,
            String labelTxt, String unitTxt,
            int min, int max, int value,
            double scale
    ) {

        setPreferredSize(dimension);
        setBackground(bg);
        setLayout(new GridBagLayout());

        double heightFactor = (dimension.height / 70.0 + dimension.width / 250.0) / 2.0;

        Font font = new Font(fontName, Font.BOLD, (int) (12 * heightFactor));

        label = new JLabel(labelTxt);
        label.setForeground(labelFontCol);
        label.setFont(font);

        valueLabel = new JLabel((value * scale) + "");
        valueLabel.setForeground(valueFontCol);
        valueLabel.setFont(font);

        unit = new JLabel(unitTxt + " ");
        unit.setForeground(unitFontCol);
        unit.setFont(font);

        slider = new Slider(
                getBackground(), thumbColor, trackColor,
                min, max, value
        );

        addComponents();

        this.scale = scale;

    }

    public double getSliderValue() {
        return slider.getValue() * scale;
    }

    public void updateValueLabel() {

        double sliderValue = slider.getValue() * scale;
        valueLabel.setText(String.format("%.1f", sliderValue));

    }

    public void addAction(ChangeListener changeListener) {

        slider.addChangeListener(changeListener);

    }

    private void addComponents() {

        GridBagConstraints gbc = new GridBagConstraints();

        gbc.insets = new Insets(5, 5, 5, 5);

        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.weightx = 1.0;
        gbc.anchor = GridBagConstraints.WEST;
        add(label, gbc);

        gbc.gridx = 1;
        gbc.weightx = 0;
        add(valueLabel, gbc);

        gbc.gridx = 2;
        gbc.anchor = GridBagConstraints.EAST;
        gbc.insets = new Insets(5, 0, 5, 5);
        add(unit, gbc);

        gbc.gridx = 0;
        gbc.gridy = 1;
        gbc.gridwidth = 3;
        gbc.weightx = 1.0;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        add(slider, gbc);

    }

    private static class Slider extends JSlider {

        public Slider(
                Color bg, Color thumbColor, Color trackColor,
                int min, int max, int value
        ) {

            super(min, max, value);

            setBackground(bg);
            setUI(getCustomUI(this, thumbColor, trackColor));
            setFocusable(false);

        }

        private BasicSliderUI getCustomUI(JSlider jSlider, Color thumbColor, Color sliderTrackColor) {

            return new BasicSliderUI(jSlider) {
                @Override
                public void paintTrack(Graphics g) {

                    Graphics2D g2 = (Graphics2D) g.create();

                    g2.setRenderingHint(
                            RenderingHints.KEY_ANTIALIASING,
                            RenderingHints.VALUE_ANTIALIAS_ON
                    );

                    g2.setColor(sliderTrackColor);

                    g2.fillRoundRect(
                            trackRect.x,
                            trackRect.y + trackRect.height / 2 - 3,
                            trackRect.width,
                            6,
                            6, 6
                    );

                    g2.dispose();
                }

                @Override
                public void paintThumb(Graphics g) {

                    Graphics2D g2 = (Graphics2D) g.create();

                    g2.setRenderingHint(
                            RenderingHints.KEY_ANTIALIASING,
                            RenderingHints.VALUE_ANTIALIAS_ON
                    );

                    g2.setColor(thumbColor);

                    g2.fillRoundRect(
                            thumbRect.x,
                            thumbRect.y,
                            thumbRect.width,
                            thumbRect.height,
                            12,
                            12
                    );

                    g2.dispose();
                }

            };

        }

    }

}