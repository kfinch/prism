package frontEnd;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Font;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.awt.event.ActionEvent;
import java.awt.event.KeyEvent;

import javax.swing.AbstractAction;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JComponent;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JSpinner;
import javax.swing.KeyStroke;
import javax.swing.SpinnerNumberModel;
import javax.swing.SwingConstants;

import backEnd.EnemyWaveGenerator;
import backEnd.GameRunner;

public class PreferencesPanel extends JPanel {

    private static final int DEFAULT_ENEMY_COUNT_PERCENT = 100;
    private static final int DEFAULT_WAVE_SPACING_SECONDS =
            EnemyWaveGenerator.DEFAULT_WAVE_DOWNTIME * GameRunner.STEP_DURATION / 1000;

    private final PrismFrontEnd parent;
    private final JSpinner enemyCountSpinner;
    private final JSpinner waveSpacingSpinner;

    public PreferencesPanel(PrismFrontEnd parent) {
        this.parent = parent;
        this.enemyCountSpinner = new JSpinner(new SpinnerNumberModel(DEFAULT_ENEMY_COUNT_PERCENT, 25, 200, 25));
        this.waveSpacingSpinner = new JSpinner(new SpinnerNumberModel(DEFAULT_WAVE_SPACING_SECONDS, 1, 60, 1));

        setLayout(new BorderLayout(0, 24));
        setBackground(Color.white);
        setBorder(BorderFactory.createEmptyBorder(50, 90, 50, 90));

        JLabel title = new JLabel("PREFERENCES", SwingConstants.CENTER);
        title.setFont(new Font(Font.SANS_SERIF, Font.BOLD, 42));
        title.setForeground(Color.red);
        add(title, BorderLayout.NORTH);

        JPanel settings = new JPanel(new GridBagLayout());
        settings.setOpaque(false);
        GridBagConstraints constraints = new GridBagConstraints();
        constraints.insets = new Insets(12, 12, 12, 12);
        constraints.anchor = GridBagConstraints.WEST;

        constraints.gridx = 0;
        constraints.gridy = 0;
        settings.add(createSettingLabel("Enemy count"), constraints);
        constraints.gridx = 1;
        settings.add(enemyCountSpinner, constraints);
        constraints.gridx = 2;
        settings.add(createSettingLabel("% of normal wave size"), constraints);

        constraints.gridx = 0;
        constraints.gridy = 1;
        settings.add(createSettingLabel("Wave spacing"), constraints);
        constraints.gridx = 1;
        settings.add(waveSpacingSpinner, constraints);
        constraints.gridx = 2;
        settings.add(createSettingLabel("seconds between waves"), constraints);

        constraints.gridx = 0;
        constraints.gridy = 2;
        constraints.gridwidth = 3;
        constraints.insets = new Insets(24, 12, 12, 12);
        JLabel explanation = new JLabel("Settings apply when the next game starts.", SwingConstants.CENTER);
        explanation.setFont(new Font(Font.SANS_SERIF, Font.PLAIN, 16));
        settings.add(explanation, constraints);
        add(settings, BorderLayout.CENTER);

        JButton backButton = new JButton("Back to Main Menu");
        backButton.addActionListener(event -> parent.swapToMenuPanel());
        JPanel buttonPanel = new JPanel();
        buttonPanel.setOpaque(false);
        buttonPanel.add(backButton);
        add(buttonPanel, BorderLayout.SOUTH);

        getInputMap(JComponent.WHEN_ANCESTOR_OF_FOCUSED_COMPONENT)
                .put(KeyStroke.getKeyStroke(KeyEvent.VK_ESCAPE, 0), "backToMenu");
        getActionMap().put("backToMenu", new AbstractAction() {
            @Override
            public void actionPerformed(ActionEvent event) {
                parent.swapToMenuPanel();
            }
        });
    }

    private JLabel createSettingLabel(String text) {
        JLabel label = new JLabel(text);
        label.setFont(new Font(Font.SANS_SERIF, Font.PLAIN, 20));
        return label;
    }

    public double getEnemyCountMultiplier() {
        return ((Number) enemyCountSpinner.getValue()).doubleValue() / 100.0;
    }

    public int getWaveSpacingFrames() {
        int spacingSeconds = ((Number) waveSpacingSpinner.getValue()).intValue();
        return spacingSeconds * 1000 / GameRunner.STEP_DURATION;
    }

    public void focusControls() {
        enemyCountSpinner.requestFocusInWindow();
    }
}
