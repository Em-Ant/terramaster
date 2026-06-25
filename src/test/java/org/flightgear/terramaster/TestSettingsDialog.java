package org.flightgear.terramaster;
import static org.junit.Assert.assertEquals;
import static org.mockito.Mockito.doReturn;
import static org.mockito.Mockito.mock;

import java.awt.AWTException;
import java.awt.Component;
import java.awt.Container;
import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.util.Properties;
import java.util.logging.Level;
import java.util.logging.Logger;

import javax.swing.JButton;
import javax.swing.JCheckBox;
import javax.swing.JProgressBar;
import javax.swing.SwingUtilities;

import org.junit.Before;
import org.junit.Test;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

public class TestSettingsDialog {
  @Mock
  TerraMaster tm;
  private JProgressBar mockProgress;
  private Properties props = new Properties();
  File scnDir = null;

  @Before
  public void initMocks() throws AWTException, IOException {
    MockitoAnnotations.initMocks(this);
    tm.frame = mock(MapFrame.class);
    mockProgress = mock(JProgressBar.class);
    tm.frame.progressBar = mockProgress;
    tm.frame.butStop = mock(JButton.class);
    tm.frame.map = mock(MapPanel.class);
    doReturn(props).when(tm).getProps();
    tm.getProps().setProperty(TerraMasterProperties.LOG_LEVEL, Level.ALL.toString());
    scnDir = Files.createTempDirectory("").toFile();

    tm.getProps().setProperty(TerraMasterProperties.SCENERY_PATH, scnDir.getAbsolutePath());
    tm.log = Logger.getAnonymousLogger();

    HTTPTerraSync ts = new HTTPTerraSync(tm);
    ts.start();
    ts.setScnPath(scnDir);
    
    doReturn(ts).when(tm).getTileService();
    
    
    Runtime.getRuntime().addShutdownHook(new Thread() {
      @Override
      public void run() {
        scnDir.delete();
      }
    });

    Runtime.getRuntime().addShutdownHook(new Thread() {
      @Override
      public void run() {
        scnDir.delete();
      }
    });
  }

  @Test
  public void test() throws Exception {
    SettingsDialog sd = new SettingsDialog(tm);
    SwingUtilities.invokeAndWait(() -> {
      JCheckBox roads = findRoads(sd);
      if (roads != null)
        roads.doClick();
    });
    assertEquals("Roads must be set to true in the settings.", Boolean.TRUE.toString(), props.getProperty(TerraSyncDirectoryType.ROADS.name()));
  }

  private JCheckBox findRoads(Container container) {
    for (Component c : container.getComponents()) {
      if (c instanceof JCheckBox && TerraSyncDirectoryType.ROADS.name().equals(((JCheckBox)c).getText()))
        return (JCheckBox)c;
      if (c instanceof Container) {
        JCheckBox found = findRoads((Container)c);
        if (found != null)
          return found;
      }
    }
    return null;
  }

}
