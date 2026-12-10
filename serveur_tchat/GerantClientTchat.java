import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.Socket;
import java.util.List;

class GerantClientTchat implements Runnable
{
	private final Socket socket;
	private final List<PrintWriter> clients;
	private PrintWriter out;
	private BufferedReader in;
	private String pseudo = "Anonyme";

	public GerantClientTchat(Socket socket, List<PrintWriter> clients)
	{
		this.socket = socket;
		this.clients = clients;
	}

	private void diffuser(String message, boolean inclureExpediteur)
	{
		synchronized (clients)
		{
			for (PrintWriter pw : clients)
			{
				if (inclureExpediteur || pw != out)
				{
					pw.println(message);
				}
			}
		}
	}
	
	public void run()
	{
		try
		{
			out = new PrintWriter(socket.getOutputStream(), true);
			in = new BufferedReader(new InputStreamReader(socket.getInputStream()));

			clients.add(out);
			System.out.println("Nouvelle connexion : " + socket.getRemoteSocketAddress());

			out.println("Bienvenue sur le serveur de tchat. Entrez votre pseudo :");
			String lignePseudo = in.readLine();
			if (lignePseudo != null && !lignePseudo.trim().isEmpty())
			{
				pseudo = lignePseudo.trim();
			}

			out.println("Pseudo defini : " + pseudo + " (tapez /quit pour quitter, /pseudo <nom> pour changer)");
			diffuser("*** " + pseudo + " a rejoint le tchat ***", false);

			String message;
			while ((message = in.readLine()) != null)
			{
				message = message.trim();
				if (message.isEmpty())
				{
					continue;
				}

				if (message.equalsIgnoreCase("/quit"))
				{
					break;
				}

				if (message.toLowerCase().startsWith("/pseudo "))
				{
					String nouveauPseudo = message.substring(8).trim();
					if (!nouveauPseudo.isEmpty())
					{
						String ancienPseudo = pseudo;
						pseudo = nouveauPseudo;
						diffuser("*** " + ancienPseudo + " s'appelle maintenant " + pseudo + " ***", true);
					}
					continue;
				}

				diffuser("[" + pseudo + "] : " + message, false);
			}
		}
		catch (IOException e)
		{
			System.err.println("Connexion interrompue avec " + pseudo + " : " + e.getMessage());
		}
		
		if (out != null)
		{
			clients.remove(out);
		}
		diffuser("*** " + pseudo + " a quitte le tchat ***", false);
		System.out.println("Deconnexion de " + pseudo);
		try
		{
			socket.close();
		}
		catch (IOException e)
		{
			System.err.println("Erreur fermeture socket : " + e.getMessage());
		}
	}
}
