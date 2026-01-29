package com.hibernate.mavenProject2;

import com.hibernate.mavenProject2.Utility.HibernateUtility;

/**
 * Hello world!
 *
 */
public class App 
{
    public static void main( String[] args )
    {
        System.out.println( "Hello World!" );
        HibernateUtility.getsessionFactory();
    }
}
