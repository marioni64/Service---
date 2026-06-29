//package org.example.grusanin;
//
//import org.example.grusanin.repositories.BalanceService;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.boot.SpringApplication;
//import org.springframework.context.ApplicationContext;
//import org.springframework.stereotype.Component;
//
//import java.util.ArrayList;
//import java.util.Arrays;
//import java.util.List;
//import java.util.Map;
//import java.util.stream.Collectors;
//
//public class Main {
//
//    static void main(String[] args) {
////        ApplicationContext applicationContext = SpringApplication.run(Main.class, args);
////        BalanceService balanceService = applicationContext.getBean(BalanceService.class);
////
////        A beanA = applicationContext.getBean(A.class);
////        System.out.println(beanA);
////        System.out.println(beanA.getB());
//        C c = new C();
//
//     List<String> strok = Arrays.asList("привет меня зоыут 2312тут 44код");
//     Map<Integer, List<String>> res = c.m(strok);
//        System.out.println(res);
//
//    }
//
//}
//
//class C{
//    public Map<Integer, List<String>> m(List<String> strok){
//        return strok.stream()
//                .flatMap(x -> Arrays.stream(x.split("\\s+")))
//                .map(String::toUpperCase)
//                .filter(word -> !word.isEmpty())
//                .filter(word -> !word.matches("^\\d.*"))
//                .collect(Collectors.groupingBy(String::length));
//    }
//}
//
//@Component
//class A{
//    private B b;
//
//    @Autowired
//    public void setB(B b) {
//        this.b = b;
//    }
//
//    public B getB() {
//        return b;
//    }
//}
//@Component
//class B{
//    private A a;
//
//    @Autowired
//    public void setA(A a) {
//        this.a = a;
//    }
//
//    public A getA() {
//        return a;
//    }
//
//}
//
//interface SendMessage{
//    void sendMessage(String message);
//}
//
//@Component
//class TgMsg implements SendMessage{
//    @Override
//    public void sendMessage(String message) {
//        System.out.println(message);
//    }
//}
//@Component
//class EmailMsg implements SendMessage{
//    @Override
//    public void sendMessage(String message) {
//        System.out.println(message);
//    }
//}
//
//
//@Component
//class MainClass{
//
//
//    private final List<SendMessage> sendMessages;
//
//    @Autowired
//    public MainClass(List<SendMessage> sendMessages) {
//        this.sendMessages = sendMessages;
//    }
//
//    public void sendMessage(String message) {
//        for (SendMessage sendMessage : sendMessages) {
//            sendMessage.sendMessage(message);
//        }
//    }
//}
//
