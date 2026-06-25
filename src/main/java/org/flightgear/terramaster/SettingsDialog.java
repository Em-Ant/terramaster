package org.flightgear.terramaster;

import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.GridLayout;
import java.awt.Insets;
import java.io.File;
import java.util.ArrayList;
import java.util.Enumeration;
import java.util.logging.Level;
import java.util.logging.LogManager;
import java.util.logging.Logger;

import javax.swing.*;
import javax.swing.border.EmptyBorder;


/**
 * Settings dialog of the GUI
 *
 * @author keith.paterson
 * @author Simon
 */

public class SettingsDialog extends JDialog {

  transient Logger log = Logger.getLogger(getClass().getName());
  private final JTextField txtScenerypath;
  private final JTextField txtSceneryVersion;
  private final ArrayList<Level> levels = new ArrayList<>();
  private final JComboBox<Level> cmbLogLevel;
  private Logger root;
  private final JTextField tileage;
  private final JTextField txtSceneryUrl;
  private final TerraMaster terraMaster;

  {
    levels.add(Level.ALL);
    levels.add(Level.FINEST);
    levels.add(Level.FINER);
    levels.add(Level.INFO);
    levels.add(Level.WARNING);
    levels.add(Level.SEVERE);
  }

  /**
   * Create the dialog.
   */
  public SettingsDialog(TerraMaster terraMaster) {
    this.terraMaster = terraMaster;
    setTitle("Settings");
    setModal(true);
    setBounds(100, 100, 466, 470);
    getContentPane().setLayout(new BorderLayout());
    JPanel contentPanel = new JPanel();
    contentPanel.setBorder(new EmptyBorder(5, 5, 5, 5));
    getContentPane().add(contentPanel, BorderLayout.CENTER);
    GridBagLayout gbl_contentPanel = new GridBagLayout();
    gbl_contentPanel.columnWidths = new int[] { 0, 0, 40, 0 };
    gbl_contentPanel.rowHeights = new int[] { 0, 0, 22, 0, 0, 0 };
    gbl_contentPanel.columnWeights = new double[] { 0.0, 1.0, 1.0, Double.MIN_VALUE };
    gbl_contentPanel.rowWeights = new double[] { 0.0, 0.0, 0.0, 0.0, 0.0, 0.0 };
    contentPanel.setLayout(gbl_contentPanel);
    {
      {
        JLabel lblSceneryPath = new JLabel("Scenery Path :");
        GridBagConstraints gbc_lblSceneryPath = new GridBagConstraints();
        gbc_lblSceneryPath.insets = new Insets(0, 0, 5, 5);
        gbc_lblSceneryPath.anchor = GridBagConstraints.EAST;
        gbc_lblSceneryPath.gridx = 0;
        gbc_lblSceneryPath.gridy = 0;
        contentPanel.add(lblSceneryPath, gbc_lblSceneryPath);
      }
      {
        txtScenerypath = new JTextField();
        GridBagConstraints gbc_txtScenerypath = new GridBagConstraints();
        gbc_txtScenerypath.weightx = 4.0;
        gbc_txtScenerypath.insets = new Insets(0, 0, 5, 5);
        gbc_txtScenerypath.fill = GridBagConstraints.HORIZONTAL;
        gbc_txtScenerypath.gridx = 1;
        gbc_txtScenerypath.gridy = 0;
        contentPanel.add(txtScenerypath, gbc_txtScenerypath);
        txtScenerypath.setColumns(10);
      }
      txtScenerypath.setText((String) terraMaster.getProps().get(TerraMasterProperties.SCENERY_PATH));
    }
    final JButton selectDirectoryButton = new JButton("...");
    selectDirectoryButton.addActionListener(e -> {
      JFileChooser fc = new JFileChooser();
      fc.setFileSelectionMode(JFileChooser.DIRECTORIES_ONLY);
      fc.setCurrentDirectory(new File(txtScenerypath.getText()));

      if (fc.showOpenDialog(selectDirectoryButton) == JFileChooser.APPROVE_OPTION) {
        File f = fc.getSelectedFile();
        fc.setCurrentDirectory(f);
        txtScenerypath.setText(f.getAbsolutePath());
      }

    });
    GridBagConstraints gbc_selectDirectoryButton = new GridBagConstraints();
    gbc_selectDirectoryButton.insets = new Insets(0, 0, 5, 0);
    gbc_selectDirectoryButton.gridx = 2;
    gbc_selectDirectoryButton.gridy = 0;
    contentPanel.add(selectDirectoryButton, gbc_selectDirectoryButton);
    {
      JLabel lblSceneryVersion = new JLabel("Scenery Version :");
      GridBagConstraints gbc_lblScenerySource = new GridBagConstraints();
      gbc_lblScenerySource.anchor = GridBagConstraints.EAST;
      gbc_lblScenerySource.insets = new Insets(0, 0, 5, 5);
      gbc_lblScenerySource.gridx = 0;
      gbc_lblScenerySource.gridy = 1;
      contentPanel.add(lblSceneryVersion, gbc_lblScenerySource);
    }
    {
      JPanel buttonPane = new JPanel();
      buttonPane.setLayout(new FlowLayout(FlowLayout.RIGHT));
      getContentPane().add(buttonPane, BorderLayout.SOUTH);
      {
        JButton okButton = new JButton("OK");
        okButton.addActionListener(e -> {
          setVisible(false);
          saveValues();

        });
        okButton.setActionCommand("OK");
        buttonPane.add(okButton);
        getRootPane().setDefaultButton(okButton);
      }
      {
        JButton cancelButton = new JButton("Cancel");
        cancelButton.addActionListener(e -> setVisible(false));
        cancelButton.setActionCommand("Cancel");
        buttonPane.add(cancelButton);
      }
    }
    {
      txtSceneryVersion = new JTextField();
      txtSceneryVersion.setText(terraMaster.getProps().getProperty(TerraMasterProperties.SCENERY_VERSION, TerraMasterProperties.DEFAULT_SCENERY_VERSION));
      GridBagConstraints gbc_txtSceneryVersion = new GridBagConstraints();
      gbc_txtSceneryVersion.insets = new Insets(0, 0, 5, 5);
      gbc_txtSceneryVersion.fill = GridBagConstraints.HORIZONTAL;
      gbc_txtSceneryVersion.gridx = 1;
      gbc_txtSceneryVersion.gridy = 1;
      contentPanel.add(txtSceneryVersion, gbc_txtSceneryVersion);
      txtSceneryVersion.setColumns(10);
    }
    {
      JLabel lblNewLabel = new JLabel("Sync");
      GridBagConstraints gbc_lblNewLabel = new GridBagConstraints();
      gbc_lblNewLabel.insets = new Insets(0, 0, 5, 5);
      gbc_lblNewLabel.gridx = 0;
      gbc_lblNewLabel.gridy = 2;
      contentPanel.add(lblNewLabel, gbc_lblNewLabel);
    }
    {
      JPanel panel = new JPanel();
      GridBagConstraints gbc_panel = new GridBagConstraints();
      gbc_panel.insets = new Insets(0, 0, 5, 5);
      gbc_panel.fill = GridBagConstraints.BOTH;
      gbc_panel.gridx = 1;
      gbc_panel.gridy = 2;
      contentPanel.add(panel, gbc_panel);
      panel.setLayout(new GridLayout(0, 3, 0, 0));
      for (TerraSyncDirectoryType type : TerraSyncDirectoryType.values()) {
        JCheckBox chckbxTsdt = new JCheckBox(type.name());
        panel.add(chckbxTsdt);
        chckbxTsdt.setSelected(
                Boolean.parseBoolean(terraMaster.getProps().getProperty(type.name(), "false")));
        chckbxTsdt.addActionListener(e -> terraMaster.getProps().setProperty(type.name(),
                Boolean.toString(chckbxTsdt.isSelected())));
      }
    }
    {
      JLabel lblLogLevel = new JLabel("Log Level");
      GridBagConstraints gbc_lblLogLevel = new GridBagConstraints();
      gbc_lblLogLevel.anchor = GridBagConstraints.EAST;
      gbc_lblLogLevel.insets = new Insets(0, 0, 5, 5);
      gbc_lblLogLevel.gridx = 0;
      gbc_lblLogLevel.gridy = 3;
      contentPanel.add(lblLogLevel, gbc_lblLogLevel);
    }
    {
      cmbLogLevel = new JComboBox<>();
      cmbLogLevel.addPropertyChangeListener(evt -> {
        if (root != null)
          root.setLevel(cmbLogLevel.getItemAt(cmbLogLevel.getSelectedIndex()));
      });
      cmbLogLevel.addActionListener(e -> {
        Level newLevell = cmbLogLevel.getItemAt(cmbLogLevel.getSelectedIndex());
        root.setLevel(newLevell);
        LogManager manager = LogManager.getLogManager();
        Enumeration<String> loggers = manager.getLoggerNames();
        while (loggers.hasMoreElements()) {
          String logger = loggers.nextElement();
          Logger logger2 = manager.getLogger(logger);
          if (logger2 != null && logger2.getLevel() != null) {
            logger2.setLevel(newLevell);
          }
        }
      });
      cmbLogLevel.setModel(new DefaultComboBoxModel<>(levels.toArray(new Level[0])));
      GridBagConstraints gbc_cmbLogLevel = new GridBagConstraints();
      gbc_cmbLogLevel.insets = new Insets(0, 0, 5, 5);
      gbc_cmbLogLevel.fill = GridBagConstraints.HORIZONTAL;
      gbc_cmbLogLevel.gridx = 1;
      gbc_cmbLogLevel.gridy = 3;
      contentPanel.add(cmbLogLevel, gbc_cmbLogLevel);
    }
    {
      JLabel lblMaxTileAge = new JLabel("max tile age");
      GridBagConstraints gbc_lblMaxTileAge = new GridBagConstraints();
      gbc_lblMaxTileAge.insets = new Insets(0, 0, 5, 5);
      gbc_lblMaxTileAge.anchor = GridBagConstraints.EAST;
      gbc_lblMaxTileAge.gridx = 0;
      gbc_lblMaxTileAge.gridy = 4;
      contentPanel.add(lblMaxTileAge, gbc_lblMaxTileAge);
    }
    {
      tileage = new JTextField();
      GridBagConstraints gbc_tileage = new GridBagConstraints();
      gbc_tileage.insets = new Insets(0, 0, 5, 5);
      gbc_tileage.fill = GridBagConstraints.HORIZONTAL;
      gbc_tileage.gridx = 1;
      gbc_tileage.gridy = 4;
      contentPanel.add(tileage, gbc_tileage);
      tileage.setColumns(10);
    }
    {
      JLabel lblDays = new JLabel("days");
      GridBagConstraints gbc_lblDays = new GridBagConstraints();
      gbc_lblDays.insets = new Insets(0, 0, 5, 0);
      gbc_lblDays.gridx = 2;
      gbc_lblDays.gridy = 4;
      contentPanel.add(lblDays, gbc_lblDays);
    }
    {
      JLabel lblCustomUrl = new JLabel("Scenery URL :");
      GridBagConstraints gbc_lblCustomUrl = new GridBagConstraints();
      gbc_lblCustomUrl.insets = new Insets(0, 0, 5, 5);
      gbc_lblCustomUrl.anchor = GridBagConstraints.EAST;
      gbc_lblCustomUrl.gridx = 0;
      gbc_lblCustomUrl.gridy = 5;
      contentPanel.add(lblCustomUrl, gbc_lblCustomUrl);
    }
    {
      txtSceneryUrl = new JTextField();
      GridBagConstraints gbc_txtSceneryUrl = new GridBagConstraints();
      gbc_txtSceneryUrl.weightx = 4.0;
      gbc_txtSceneryUrl.insets = new Insets(0, 0, 5, 5);
      gbc_txtSceneryUrl.fill = GridBagConstraints.HORIZONTAL;
      gbc_txtSceneryUrl.gridx = 1;
      gbc_txtSceneryUrl.gridy = 5;
      contentPanel.add(txtSceneryUrl, gbc_txtSceneryUrl);
      txtSceneryUrl.setColumns(10);
    }
    restoreValues();
  }

  private void restoreValues() {
    root = log;
    while (root.getParent() != null)
      root = root.getParent();

    cmbLogLevel.setSelectedItem(root.getLevel());
    tileage
        .setText("" + (Integer.parseInt(terraMaster.getProps().getProperty(TerraMasterProperties.MAX_TILE_AGE, "100"))
            / (24 * 3600)));
    txtSceneryVersion.setText(terraMaster.getProps().getProperty(TerraMasterProperties.SCENERY_VERSION,
        TerraMasterProperties.DEFAULT_SCENERY_VERSION));
    txtSceneryUrl.setText(terraMaster.getProps().getProperty(TerraMasterProperties.CUSTOM_SCENERY_URL, ""));
  }

  private void saveValues() {
    try {
      String url = txtSceneryUrl.getText().trim();
      if (url.isEmpty()) {
        JOptionPane.showMessageDialog(this, "A scenery server URL is required.", "Missing URL",
            JOptionPane.WARNING_MESSAGE);
        return;
      }
      terraMaster.setMapScenery(terraMaster.getTileService().newScnMap(txtScenerypath.getText()));
      terraMaster.frame.map.repaint();
      terraMaster.getProps().setProperty(TerraMasterProperties.SCENERY_PATH, txtScenerypath.getText());
      terraMaster.getTileService().setScnPath(new File(txtScenerypath.getText()));
      terraMaster.getProps().setProperty(TerraMasterProperties.MAX_TILE_AGE,
          "" + (Integer.parseInt(tileage.getText()) * 24 * 3600));
      terraMaster.getProps().setProperty(TerraMasterProperties.SCENERY_VERSION, txtSceneryVersion.getText());
      terraMaster.getProps().setProperty(TerraMasterProperties.CUSTOM_SCENERY_URL, url);
      terraMaster.setTileService();
    } catch (Exception x) {
      log.log(Level.WARNING, x.toString(), x);
    }
  }
}
