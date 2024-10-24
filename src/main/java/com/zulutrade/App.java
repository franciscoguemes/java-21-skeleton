package com.zulutrade;

import com.zulutrade.utils.ConfigLoader;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Entry point for your application.
 *
 */
public class App 
{
    private static final Logger logger = LoggerFactory.getLogger(App.class);

    public static void main( String[] args )
    {
        logger.debug("Application started...");
        String author = ConfigLoader.get("author");
        String host = ConfigLoader.get("host");
//        System.out.println( "Hello World!" );
        logger.info("Hello from {}, this app was written by {}",host, author);
        logger.debug("Application finished...");
    }
}
