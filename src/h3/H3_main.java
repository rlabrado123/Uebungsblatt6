package h3;

public class H3_main {
public static void main(String[] args) {
	Mensch ruben = new Mensch();
	ruben.setAlter(21);
	ruben.setGebJahr(2004);
	ruben.setName("ruben");
	System.out.println(ruben.alter+" "+ ruben.gebJahr+" ");
	System.out.println(ruben.name);
}
}
