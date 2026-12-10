import java.io.IOException;
import java.io.PrintWriter;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class ServeurTchat
{
	public static final int PORT = 6000;
	private final List<PrintWriter> clients = Collections.synchronizedList(new ArrayList<>());

	public ServeurTchat()
	{
		try (ServerSocket ss = new ServerSocket(PORT))
		{
			System.out.println("Serveur de tchat demarre sur le port " + PORT);
			while (true)
			{
				Socket s = ss.accept();
				GerantClientTchat gct = new GerantClientTchat(s, clients);
				Thread t = new Thread(gct);
				t.start();
			}
		}
		catch (IOException e)
		{
			System.err.println("Erreur serveur : " + e.getMessage());
		}
	}

	public static void main(String[] args)
	{
		new ServeurTchat();
	}
}
