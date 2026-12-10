
package config;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class Main {

    public static void main(String[] args) {

        AnnotationConfigApplicationContext context =
            new AnnotationConfigApplicationContext(AppConfig.class);

        String[] beanNames = context.getBeanDefinitionNames();

        for (String beanName : beanNames) {

            if (beanName.equals("doctorService")
                    || beanName.equals("patientService")
                    || beanName.equals("appointmentService")) {

                Object bean = context.getBean(beanName);

                System.out.println("Bean Name: " + beanName);
                System.out.println("Bean Class: "
                        + bean.getClass().getName());

                System.out.println("----------------------------");
            }
        }

        context.close();
    }
}
