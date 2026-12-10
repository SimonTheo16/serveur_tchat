import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.Socket;
import java.util.Scanner;

public class ClientTchat
{
	public static void main(String[] args)
	{
		if (args.length > 0 && (args[0].equals("/?") || args[0].equals("-h") || args[0].equals("--help")))
		{
			System.out.println("Usage : java ClientTchat [hote] [port]");
			System.out.println("  hote : adresse IP ou nom du serveur (par defaut : localhost)");
			System.out.println("  port : numero de port du serveur (par defaut : 6000)");
			return;
		}

		String host = "localhost";
		int port = 6000;
		if (args.length > 0)
		{
			host = args[0];
		}
		if (args.length > 1)
		{
			port = Integer.parseInt(args[1]);
		}

		try
		{
			Socket toServer = new Socket(host, port);
			PrintWriter out = new PrintWriter(toServer.getOutputStream(), true);
			BufferedReader in = new BufferedReader(new InputStreamReader(toServer.getInputStream()));
			Scanner scanner = new Scanner(System.in);

			Thread tLecture = new Thread(new LecteurClient(in));
			tLecture.setDaemon(true);
			tLecture.start();

			while (scanner.hasNextLine())
			{
				String saisie = scanner.nextLine();
				out.println(saisie);
				if (saisie.equalsIgnoreCase("/quit"))
				{
					break;
				}
			}

			scanner.close();
			toServer.close();
		}
		catch (IOException e)
		{
			e.printStackTrace();
		}
	}
}
