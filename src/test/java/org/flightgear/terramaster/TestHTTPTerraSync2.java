package org.flightgear.terramaster;

import static org.awaitility.Awaitility.await;
import static org.junit.Assert.assertEquals;
import static org.mockito.Mockito.doReturn;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.timeout;
import static org.mockito.Mockito.verify;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Map;
import java.util.Properties;
import java.util.concurrent.TimeUnit;
import java.util.logging.Level;
import java.util.logging.Logger;

import javax.swing.JButton;
import javax.swing.JProgressBar;

import org.junit.Before;
import org.junit.Ignore;
import org.junit.Test;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

public class TestHTTPTerraSync2 {

  @Mock
  TerraMaster tm;
  private JProgressBar mockProgress;
  private HTTPTerraSync ts;
  File scnDir = null;
  private Map<TileName, TileData> mapScenery = new HashMap<>();
  private Properties props = new Properties();
  

  @Before
  public void initMocks() throws IOException {
    MockitoAnnotations.initMocks(this);
    tm.frame = mock(MapFrame.class);
    mockProgress = mock(JProgressBar.class);
    tm.frame.progressBar = mockProgress;
    tm.frame.butStop = mock(JButton.class);
    doReturn(props ).when(tm).getProps();
    tm.getProps().setProperty(TerraMasterProperties.CUSTOM_SCENERY_URL, "https://flightgear.sourceforge.net/scenery/");
    tm.getProps().setProperty(TerraMasterProperties.LOG_LEVEL, Level.ALL.toString());
    doReturn(mapScenery).when(tm).getMapScenery();
    tm.log =   Logger.getAnonymousLogger();
    scnDir = Files.createTempDirectory("").toFile();

    ts = new HTTPTerraSync(tm);
    ts.start();
    ts.setScnPath(scnDir);
    
    Runtime.getRuntime().addShutdownHook(new Thread() {
      @Override
      public void run() {
        scnDir.delete();
      }
    });
  }

  @Ignore("Requires live SourceForge mirror and scenery files on disk; environment-dependent")
  @Test
  public void testTar() throws InterruptedException {
    Collection<Syncable> m = new ArrayList<>();
    Collection<TileName> tl = new ArrayList<>();
    TileName t = new TileName("w009n70");
    t.setTypes(new TerraSyncDirectoryType[] { TerraSyncDirectoryType.OBJECTS });
    tl.add(t);
    ts.delete(tl);
    m.add(t);
    ts.sync(m, true);
    // there must be exactly 1 call
    verify(tm.frame.progressBar, timeout(100000).times(1)).setVisible(true);
    verify(tm.frame.progressBar, timeout(100000).times(1)).setVisible(false);
    assertEquals(0, ts.getSyncList().size());
    ts.quit();
    await().atMost(10, TimeUnit.SECONDS).until(() -> ts.isAlive() == false);
    assertEquals(false, ts.isAlive());

    File f = new File(scnDir, "Objects/w010n70/w009n70/2811960.stg");
    assertEquals(true, f.exists());
  }

  @Ignore("Requires live SourceForge mirror and scenery files on disk; environment-dependent")
  @Test
  public void testDirectory() throws InterruptedException {
    Collection<Syncable> m = new ArrayList<>();
    Collection<TileName> tl = new ArrayList<>();
    TileName t = new TileName("w001n53");
    t.setTypes(new TerraSyncDirectoryType[] { TerraSyncDirectoryType.OBJECTS });
    tl.add(t);
    ts.delete(tl);
    m.add(t);
    ts.sync(m, true);
    // there must be exactly 1 call
    verify(tm.frame.progressBar, timeout(100000).times(1)).setVisible(true);
    verify(tm.frame.progressBar, timeout(100000).times(1)).setVisible(false);
    assertEquals(0, ts.getSyncList().size());
    File f = new File(scnDir, "Objects/w010n50/w001n53/2941888.stg");
    assertEquals(true, f.exists());
    ts.delete(tl);
    assertEquals(false, f.exists());
    
    ts.quit();
    await().atMost(10, TimeUnit.SECONDS).until(() -> ts.isAlive() == false);
    assertEquals(false, ts.isAlive());

  }

  @Ignore("Requires live SourceForge mirror and scenery files on disk; environment-dependent")
  @Test
  public void testTarModels() throws InterruptedException {
    Collection<Syncable> m = new ArrayList<>();
    m.add(new ModelsSync());
    ts.sync(m, true);
    // there must be exactly 1 call
    verify(tm.frame.progressBar, timeout(100000).times(1)).setVisible(true);
    verify(tm.frame.progressBar, timeout(300000).times(1)).setVisible(false);
    assertEquals(0, ts.getSyncList().size());
    ts.quit();
    await().atMost(20, TimeUnit.SECONDS).until(() -> ts.isAlive() == false);
    assertEquals(false, ts.isAlive());

    File f = new File(scnDir, "Models/Effects/taxilampblue.png");
    assertEquals(true, f.exists());
  }

}
