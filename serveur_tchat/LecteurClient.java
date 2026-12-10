import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.Socket;
import java.util.Scanner;

class LecteurClient implements Runnable
{
	private BufferedReader in;

	public LecteurClient(BufferedReader in)
	{
		this.in = in;
	}

	public void run()
	{
		try
		{
			String ligne;
			while ((ligne = in.readLine()) != null)
			{
				System.out.println(ligne);
			}
		}
		catch (IOException e)
		{
			System.out.println("Deconnecte du serveur.");
		}
	}
}
