Scenario:
Un sistema deve inviare notifiche rapide a più client senza necessità di risposta.

Obiettivo:
Capire quando è opportuno usare UDP invece di TCP.

Requisiti:
Server - invia notifiche periodiche (broadcast/unicast secondo la rete disponibile), ad es.: - NOTIFICA: Sistema operativo aggiornato
Client - riceve e visualizza le notifiche

Vincoli:
•	uso di DatagramSocket
•	comunicazione unidirezionale

Estensioni:
•	confronto tempi TCP vs UDP
•	perdita simulata di pacchetti

