package workshop.book.control;

import workshop.book.entity.Magazine;
import workshop.book.entity.Novel;
import workshop.book.entity.Publication;
import workshop.book.entity.ReferenceBook;

public class ManageBook {
	public static void main(String[] args) {
		Publication[] pubs = new Publication[5];

		pubs[0] = new Magazine("마이크로소프트", "2007-10-01", 328, 9900, "매월");
		pubs[1] = new Magazine("경영과컴퓨터", "2007-10-03", 316, 9000, "매월");
		pubs[2] = new Novel("빠삐용", "2007-07-01", 396, 9800, "베르나르베르베르", "현대소설");
		pubs[3] = new Novel("남한산성", "2007-04-14", 383, 11000, "김훈", "대하소설");
		pubs[4] = new ReferenceBook("실용주의프로그래머", "2007-01-14", 496, 25000, "소프트웨어공학");

		for (Publication pub : pubs) {
			System.out.println(pub);
			System.out.println("할인 전 가격 : " + pub.getPrice());
			modifyPrice(pub);
			System.out.println("할인 후 가격 : " + pub.getPrice());
			System.out.println("---");
		}
	}

	// pub는 다형적(polymorphic) argument
	private static void modifyPrice(Publication pub) {
		double rate = 0.0;
		if (pub instanceof Magazine)
			rate = 0.6;
		else if (pub instanceof Novel)
			rate = 0.8;
		else if (pub instanceof ReferenceBook)
			rate = 0.9;
		pub.setPrice((int) (pub.getPrice() * rate));
	}
}
