package MethodChainingQuestions;
//.A school management system allows administrators to create
//student profiles by setting multiple attributes such as name, age, and class.
public class question2 {
		private String name;
		private int age;
		private int classs;
		question2 setName(String name) {
			this.name=name;
			return this;
		}
		public String getName() {
			return name;
		}
		question2 setAge(int age) {
			this.age=age;
			return this;
		}
		public int getAge() {
			return age;
		}
		question2 setClasss(int classs) {
			this.classs=classs;
			return this;
		}
		public int getClasss() {
			return classs;
		}
		public static void main(String[] args) {
			question2 q=new question2();
			q.setName("Chotu").setAge(21).setClasss(16);
			System.out.print("The detailes of the student using method chaining is :  ");
			System.out.print(q.getName()+"   "+ q.getAge()+"   "+q.getClasss());
			
		}
}
