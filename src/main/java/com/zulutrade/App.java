package com.zulutrade;

import com.zulutrade.utils.ConfigLoader;
import lombok.extern.slf4j.Slf4j;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/** Entry point for your application. */
public class App {
    private static final Logger log = LoggerFactory.getLogger(App.class);

  public static void main(String[] args) {
    log.debug("Application started...");
    String author = ConfigLoader.get("author");
    String host = ConfigLoader.get("host");
    //        System.out.println( "Hello World!" );
    log.info("Hello from {}, this app was written by {}", host, author);
    log.debug("Application finished...");
  }
}
