package com.zulutrade;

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
//        System.out.println( "Hello World!" );
        logger.info("Hello World!");
        logger.debug("Application finished...");
    }
}
