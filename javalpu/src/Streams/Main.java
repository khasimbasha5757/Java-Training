package Streams;
import java.util.*;
public class Main {
			public static void main(String[] args) {
					List<Employe> l=new ArrayList<>();
					l.add(new Employe(101,"Bob",50000));
					l.add(new Employe(102,"NTR",40000));
					l.add(new Employe(103,"PB",12000));
					l.stream()
					.filter(a->a.getSalary()>25000).forEach(System.out::println);																																																																																																																																																																																									
			}
}
