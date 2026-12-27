package it.desimone.GestioneTorneo;

import java.util.logging.Level;

import it.desimone.risiko.torneo.batch.Sorteggiatore;
import it.desimone.risiko.torneo.utils.TipoTorneo;
import it.desimone.utils.MyLogger;

public class SorteggiatoreTest {

	public static void main(String[] args) {
		MyLogger.setConsoleLogLevel(Level.ALL);
		testNumeroSemiFinaliMasterORaduni();
	}

	
	private static void testNumeroSemiFinaliMasterORaduni() {
		Sorteggiatore.numeroSemiFinaliMasterORaduni(TipoTorneo.RadunoNazionale, 76, 80);
		Sorteggiatore.numeroSemiFinaliMasterORaduni(TipoTorneo.RadunoNazionale, 77, 80);
		Sorteggiatore.numeroSemiFinaliMasterORaduni(TipoTorneo.RadunoNazionale, 77, 77);
		Sorteggiatore.numeroSemiFinaliMasterORaduni(TipoTorneo.RadunoNazionale, 78, 80);
		Sorteggiatore.numeroSemiFinaliMasterORaduni(TipoTorneo.RadunoNazionale, 80, 80);
		Sorteggiatore.numeroSemiFinaliMasterORaduni(TipoTorneo.RadunoNazionale, 80, 81);
		Sorteggiatore.numeroSemiFinaliMasterORaduni(TipoTorneo.RadunoNazionale, 79, 80);
		Sorteggiatore.numeroSemiFinaliMasterORaduni(TipoTorneo.RadunoNazionale, 79, 81);
		Sorteggiatore.numeroSemiFinaliMasterORaduni(TipoTorneo.RadunoNazionale, 76, 79);
		Sorteggiatore.numeroSemiFinaliMasterORaduni(TipoTorneo.RadunoNazionale, 77, 79);
		Sorteggiatore.numeroSemiFinaliMasterORaduni(TipoTorneo.RadunoNazionale, 78, 79);
		Sorteggiatore.numeroSemiFinaliMasterORaduni(TipoTorneo.RadunoNazionale, 79, 79);
		Sorteggiatore.numeroSemiFinaliMasterORaduni(TipoTorneo.RadunoNazionale, 80, 79);
		
		Sorteggiatore.numeroSemiFinaliMasterORaduni(TipoTorneo.MasterRisiko, 96, 100);
		Sorteggiatore.numeroSemiFinaliMasterORaduni(TipoTorneo.MasterRisiko, 97, 100);
		Sorteggiatore.numeroSemiFinaliMasterORaduni(TipoTorneo.MasterRisiko, 97, 97);
		Sorteggiatore.numeroSemiFinaliMasterORaduni(TipoTorneo.MasterRisiko, 98, 100);		
		Sorteggiatore.numeroSemiFinaliMasterORaduni(TipoTorneo.MasterRisiko, 99, 100);
		Sorteggiatore.numeroSemiFinaliMasterORaduni(TipoTorneo.MasterRisiko, 100, 100);
		Sorteggiatore.numeroSemiFinaliMasterORaduni(TipoTorneo.MasterRisiko, 100, 101);
		Sorteggiatore.numeroSemiFinaliMasterORaduni(TipoTorneo.MasterRisiko, 99, 101);
		Sorteggiatore.numeroSemiFinaliMasterORaduni(TipoTorneo.MasterRisiko, 96, 99);
		Sorteggiatore.numeroSemiFinaliMasterORaduni(TipoTorneo.MasterRisiko, 97, 99);
		Sorteggiatore.numeroSemiFinaliMasterORaduni(TipoTorneo.MasterRisiko, 98, 99);
		Sorteggiatore.numeroSemiFinaliMasterORaduni(TipoTorneo.MasterRisiko, 99, 99);
		Sorteggiatore.numeroSemiFinaliMasterORaduni(TipoTorneo.MasterRisiko, 100, 99);
	}
}
