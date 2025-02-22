module com.franciscoguemes.skeleton {
    requires java.desktop;
    requires ch.qos.logback.classic;
    requires ch.qos.logback.core;
    requires org.slf4j;
    requires jakarta.mail;
    requires jakarta.servlet;

    exports com.franciscoguemes.skeleton.utils; // Exporting the utils package
}