package day1;

import java.util.Iterator;
import java.util.LinkedList;
import java.util.Scanner;

class Song{
	String name;
	String singer;
	public Song(String name,String singer) {
		this.name=name;
		this.singer=singer;
	}
	public String  toString() {
		return this.name +" " + this.singer;
	}
}
public class Task1 {
	static Scanner sc=new Scanner(System.in);
	public static void main(String []args) {
		
		LinkedList<Song>l=new LinkedList<>();
		while (true){
		System.out.println("what to perform");
		System.out.println("1 :add 2:delete 3:move to top  4:display 5:exit ");
		int ch=sc.nextInt();
		sc.nextLine();
		if(ch==5) {
			break;
		}
		switch(ch) {
		case 1:{
			addSong(l);
			break;}
		case 2:{
			delete(l);
		}
		case 3:{
			move(l);
		}
		case 4:{
			display(l);
			break;}
		
		}
		
		
		}
		
		
	}
	public static void addSong(LinkedList l) {
		System.out.println("Enter song name");
		String na=sc.nextLine();
		System.out.println("Enter singer name");
		String siNa=sc.nextLine();
		Song s=new Song(na,siNa);
		l.add(s);
	}
	public static void display(LinkedList l) {
		System.out.println(l);
	}
	public static void delete(LinkedList l) {
		System.out.println("Enter name of the song");
		String na=sc.nextLine();
		Iterator<Song>i=l.iterator();
		while(i.hasNext()) {
			Song s=i.next();
			if(s.name.equals(na)) {
				i.remove();
			}
		}
	}
	public static void move(LinkedList l) {
		
	}
	
	
}
