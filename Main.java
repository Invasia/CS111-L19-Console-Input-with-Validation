import java.util.Scanner;

public class Main
{
	public static void main(String[] args)
	{
		Scanner keyboard = new Scanner(System.in);

		NetflixOriginal[] userShows = new NetflixOriginal[2];

		for(int i = 0; i < userShows.length; i++)
		{
			userShows[i] = Main.instantiateFromInput(keyboard);
			System.out.println(userShows[i]);
		}

		keyboard.close();
	}

	public static NetflixOriginal instantiateFromInput(Scanner keyboard)
	{
		//TODO: Print the show info
		System.out.print("Please enter the name of the show: ");
		String name = keyboard.nextLine();

		double starRating = 0; //-1 is our sentinel value or we do 0
		while(true)
		{
			System.out.print("Please enter the star rating: ");

			if(keyboard.hasNextDouble())
			{
				starRating = keyboard.nextDouble();
				keyboard.nextLine();

				if(starRating >= 0.0 && starRating <= 5.0)
				{
					break;
				}
			}
			else
			{
				keyboard.nextLine(); //Clears buffer
			}
		}

		String genre = "";
		boolean validGenre = false;

		while(!validGenre)
		{
			System.out.print("Please enter the genre: ");
			genre = keyboard.nextLine();
			NetflixOriginal temp = new NetflixOriginal();
			validGenre = temp.setGenre(genre);
		}

		return new NetflixOriginal(name, starRating, genre);
	}

}