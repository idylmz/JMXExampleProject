package com.example.demo;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import javax.management.MBeanServer;
import javax.management.ObjectName;
import java.lang.management.ManagementFactory;
import java.rmi.registry.LocateRegistry;
import javax.management.remote.JMXConnectorServer;
import javax.management.remote.JMXConnectorServerFactory;
import javax.management.remote.JMXServiceURL;

@Configuration
public class JmxConfig {

    @Bean
    public AppMetrics appMetricsMBean() throws Exception {
        MBeanServer mbs = ManagementFactory.getPlatformMBeanServer();

        ObjectName name = new ObjectName("com.example.demo:type=ApplesAndOranges");
        AppMetrics mbean = new AppMetrics();

        // JVM'in platform MBeanServer'ına register et
        if (!mbs.isRegistered(name)) {
            mbs.registerMBean(mbean, name);
        }

        return mbean;
    }

    @Bean(initMethod = "start", destroyMethod = "stop")
    public JmxRmiServer jmxRmiServer() {
        // default port: 9999
        return new JmxRmiServer(9999);
    }

    /**
     * RMI üstünden JMX connector açan helper sınıf.
     */
    public static class JmxRmiServer {

        private final int port;
        private JMXConnectorServer connectorServer;

        public JmxRmiServer(int port) {
            this.port = port;
        }

        public void start() throws Exception {
            MBeanServer mbs = ManagementFactory.getPlatformMBeanServer();

            // RMI registry'yi başlat (yoksa)
            LocateRegistry.createRegistry(port);

            // JMX RMI URL
            String urlString = String.format(
                    "service:jmx:rmi:///jndi/rmi://0.0.0.0:%d/jmxrmi", port);
            JMXServiceURL url = new JMXServiceURL(urlString);

            connectorServer = JMXConnectorServerFactory
                    .newJMXConnectorServer(url, null, mbs);
            connectorServer.start();

            System.out.println("JMX RMI connector started on: " + urlString);
        }

        public void stop() throws Exception {
            if (connectorServer != null) {
                connectorServer.stop();
            }
        }
    }
}