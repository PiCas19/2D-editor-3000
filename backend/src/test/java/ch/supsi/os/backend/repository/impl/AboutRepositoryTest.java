package ch.supsi.os.backend.repository.impl;

import ch.supsi.os.backend.config.repository.AboutRepositoryTestModule;
import ch.supsi.os.backend.repository.api.IAboutRepository;
import ch.supsi.os.backend.service.domain.Developer;
import com.google.inject.Guice;
import com.google.inject.Inject;
import com.google.inject.Injector;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.lang.reflect.Field;
import java.nio.charset.StandardCharsets;
import java.util.List;
import java.util.Properties;

import static org.junit.jupiter.api.Assertions.*;

class AboutRepositoryTest {
    @Inject
    private IAboutRepository aboutRepository;

    private void setProperties(String props) throws Exception {
        Field f = AboutRepository.class.getDeclaredField("aboutProperties");
        f.setAccessible(true);
        Properties p = new Properties();
        InputStream in = new ByteArrayInputStream(props.getBytes(StandardCharsets.UTF_8));
        p.load(in);
        f.set(aboutRepository, p);
    }

    @BeforeEach
    void setUp() throws Exception {
        Injector injector = Guice.createInjector(new AboutRepositoryTestModule());
        injector.injectMembers(this);
        String validProps = "version=1.0.0\nbuild.date=2024/05/10 15:30:00 +0000\n" +
                "developer.1.name=DevName\n" +
                "developer.1.email=dev@example.com\n" +
                "developer.1.role=DevRole\n";
        setProperties(validProps);
    }

    @Test
    void testGetNumberVersion() {
        assertEquals("1.0.0", aboutRepository.getNumberVersion());
    }

    @Test
    void testGetBuildDateValid() {
        String date = aboutRepository.getBuildDate("en");
        assertTrue(date.contains("2024"));
    }

    @Test
    void testGetDevelopers() {
        List<Developer> devs = aboutRepository.getDevelopers();
        assertEquals(1, devs.size());
        assertEquals("DevName", devs.get(0).getName());
        assertEquals("dev@example.com", devs.get(0).getEmail());
        assertEquals("DevRole", devs.get(0).getRole());
    }

    @Test
    void testGetBuildDateInvalid() throws Exception {
        String invalidProps = "version=2.0.0\nbuild.date=abc\n";
        setProperties(invalidProps);
        String date = aboutRepository.getBuildDate("en");
        assertTrue(date.length() > 0);
    }

    @Test
    void testNoDevelopers() throws Exception {
        String noDevProps = "version=1.0.0\nbuild.date=2024/05/10 15:30:00 +0000\n";
        setProperties(noDevProps);
        List<Developer> devs = aboutRepository.getDevelopers();
        assertTrue(devs.isEmpty());
    }

    @Test
    void testPartialDeveloperMissingRole() throws Exception {
        String partialDevProps = "version=1.0.0\nbuild.date=2024/05/10 15:30:00 +0000\n" +
                "developer.1.name=HalfDev\n" +
                "developer.1.email=half@example.com\n";
        setProperties(partialDevProps);
        List<Developer> devs = aboutRepository.getDevelopers();
        assertTrue(devs.isEmpty());
    }

    @Test
    void testPartialDeveloperMissingName() throws Exception {
        String props = "version=1.0.0\nbuild.date=2024/05/10 15:30:00 +0000\n" +
                "developer.1.email=dev@example.com\n" +
                "developer.1.role=DevRole\n";
        setProperties(props);
        List<Developer> devs = aboutRepository.getDevelopers();
        assertTrue(devs.isEmpty());
    }

    @Test
    void testPartialDeveloperMissingEmail() throws Exception {
        String props = "version=1.0.0\nbuild.date=2024/05/10 15:30:00 +0000\n" +
                "developer.1.name=DevName\n" +
                "developer.1.role=DevRole\n";
        setProperties(props);
        List<Developer> devs = aboutRepository.getDevelopers();
        assertTrue(devs.isEmpty());
    }

    @Test
    void testMissingVersion() throws Exception {
        String noVersionProps = "build.date=2024/05/10 15:30:00 +0000\n";
        setProperties(noVersionProps);
        assertNull(aboutRepository.getNumberVersion());
    }

    @Test
    void testMissingBuildDate() throws Exception {
        String noDateProps = "version=3.0.0\n";
        setProperties(noDateProps);
        String date = aboutRepository.getBuildDate("en");
        assertEquals("", date);
    }

    @Test
    void testDifferentLanguage() throws Exception {
        String props = "version=1.0.0\nbuild.date=2024/05/10 15:30:00 +0000\n";
        setProperties(props);
        String date = aboutRepository.getBuildDate("it");
        assertTrue(date.contains("2024"));
    }

    @Test
    void testEmptyProperties() throws Exception {
        setProperties("");
        assertNull(aboutRepository.getNumberVersion());
        String date = aboutRepository.getBuildDate("en");
        assertEquals("", date);
        List<Developer> devs = aboutRepository.getDevelopers();
        assertTrue(devs.isEmpty());
    }

    @Test
    void testParseExceptionCoverage() throws Exception {
        String props = "version=1.0.0\nbuild.date=9999/99/99 99:99:99 +9999\n";
        setProperties(props);
        String date = aboutRepository.getBuildDate("en");
        assertTrue(date.length() > 0);
    }

    @Test
    void testMultipleDevelopersAndBreak() throws Exception {
        String props = "version=1.0.0\nbuild.date=2024/05/10 15:30:00 +0000\n" +
                "developer.1.name=DevName1\ndeveloper.1.email=dev1@example.com\ndeveloper.1.role=Role1\n" +
                "developer.2.name=DevName2\ndeveloper.2.email=dev2@example.com\ndeveloper.2.role=Role2\n" +
                "developer.3.name=DevName3\ndeveloper.3.email=dev3@example.com\n"; // Missing role for 3rd dev
        setProperties(props);
        List<Developer> devs = aboutRepository.getDevelopers();
        assertEquals(2, devs.size());
        assertEquals("DevName1", devs.get(0).getName());
        assertEquals("DevName2", devs.get(1).getName());
    }

    @Test
    void testNullBuildDate() throws Exception {
        String props = "version=1.0.0\nbuild.date=\n";
        setProperties(props);
        assertEquals("", aboutRepository.getBuildDate("en"));
    }

    @Test
    void testEmptyBuildDate() throws Exception {
        String props = "version=1.0.0\nbuild.date=   \n";
        setProperties(props);
        assertEquals("", aboutRepository.getBuildDate("en"));
    }

    @Test
    void testInvalidLanguageTag() throws Exception {
        String props = "version=1.0.0\nbuild.date=2024/05/10 15:30:00 +0000\n";
        setProperties(props);
        String date = aboutRepository.getBuildDate("invalid_tag");
        assertTrue(date.contains("2024"));
    }

    @Test
    void testSkippedDeveloperNumber() throws Exception {
        String props = "version=1.0.0\nbuild.date=2024/05/10 15:30:00 +0000\n" +
                "developer.1.name=Dev1\ndeveloper.1.email=dev1@example.com\ndeveloper.1.role=Role1\n" +
                "developer.3.name=Dev3\ndeveloper.3.email=dev3@example.com\ndeveloper.3.role=Role3\n";
        setProperties(props);
        List<Developer> devs = aboutRepository.getDevelopers();
        assertEquals(1, devs.size());
        assertEquals("Dev1", devs.get(0).getName());
    }
}
