//package com.example.modules.front.conn;
//
//import org.apache.hadoop.conf.Configuration;
//import org.apache.hadoop.fs.FileSystem;
//import org.apache.hadoop.fs.Path;
//
//import java.io.IOException;
//
///**
// * User: lanxinghua
// * Date: 2019/3/20 11:22
// * Desc: 连接Hadoop
// */
//public class HdfsConn {
//    private FileSystem fileSystem = null;
//    private Configuration configuration = null;
////    private static final String serverUrl = "";
////    private static final String HADOOP_HOME = "";
//
//    private static final String serverUrl = "";
//    private static final String HADOOP_HOME = "";
//
//
//    //创建单例
//    private static class SingletonHolder{
//        private static final HdfsConn INSTANCE = new HdfsConn();
//    }
//
//    //初始化
//    private HdfsConn(){
//        try {
//            configuration = new Configuration();
//            configuration.set("fs.defaultFS", serverUrl);
////            /*System.setProperty("HADOOP_USER_NAME", "hdfs");
////            System.setProperty("HADOOP_USER_NAME", "root");
//            System.setProperty("hadoop.home.dir", HADOOP_HOME);
//            configuration.set("dfs.permissions", "false");
//            fileSystem = FileSystem.get(configuration);
//        } catch (IOException e) {
//            e.printStackTrace();
//        }
//    }
//
//    public static FileSystem getFileSystem() {
//        return SingletonHolder.INSTANCE.fileSystem;
//    }
//
//    public static Configuration getConfiguration() {
//        return SingletonHolder.INSTANCE.configuration;
//    }
//
//    public static void main(String[] args) throws Exception{
//        String dir = "/cxx/aa";
//        FileSystem fs = getFileSystem();
//        if (!fs.exists(new Path(dir))) {
//            fs.mkdirs(new Path(dir));
//        }
//    }
//
//}
package com.example.modules.front.conn;

import org.apache.hadoop.conf.Configuration;
import org.apache.hadoop.fs.FileSystem;
import org.apache.hadoop.fs.Path;

import java.io.IOException;

/**
 * User: lanxinghua
 * Date: 2019/3/20 11:22
 * Desc: 连接Hadoop
 */
public class HdfsConn {
    private FileSystem fileSystem = null;
    private Configuration configuration = null;
//    private static final String serverUrl = ""; // Modify with your Hadoop cluster address
    private static final String serverUrl = ""; // Modify with your Hadoop cluster address

    // Create a singleton
    private static class SingletonHolder {
        private static final HdfsConn INSTANCE = new HdfsConn();
    }

    // Initialize
    private HdfsConn() {
        try {
            configuration = new Configuration();
            configuration.set("fs.defaultFS", serverUrl);
            configuration.set("dfs.permissions", "false");
            fileSystem = FileSystem.get(configuration);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public static FileSystem getFileSystem() {
        return SingletonHolder.INSTANCE.fileSystem;
    }

    public static Configuration getConfiguration() {
        return SingletonHolder.INSTANCE.configuration;
    }

    public static void main(String[] args) throws Exception {
        String dir = "/cxx/aa";
        FileSystem fs = getFileSystem();
        if (!fs.exists(new Path(dir))) {
            fs.mkdirs(new Path(dir));
        }
    }
}
