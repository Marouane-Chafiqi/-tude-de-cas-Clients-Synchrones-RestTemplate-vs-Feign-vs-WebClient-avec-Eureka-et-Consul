# Lab : RestTemplate, Feign, WebClient avec Eureka et Consul

## Lancer
    docker compose --env-file eureka.env up --build -d
Arrêter avant de changer de mode :

    docker compose --env-file eureka.env down
    docker compose --env-file consul.env up --build -d

- Eureka : http://localhost:8761, Consul : http://localhost:8500 (captures pour le rendu)
- Test : http://localhost:8081/api/clients/1/car/rest (ou /feign, /webclient)
- Attendre environ 30 à 60 s après le démarrage (enregistrement).

## Charge
    bash run-tests.sh eureka
Relevez avg, p95 et débit dans `results/<mode>/<méthode>-<charge>-report/index.html`.
Faites un premier passage à blanc pour chauffer la JVM.

## Pannes (pendant un test : `jmeter -n -t load.jmx -Jduration=90 -Jthreads=10 -l panne.jtl`)
    docker compose --env-file eureka.env stop service-voiture
    docker compose --env-file eureka.env start service-voiture
Même chose avec `eureka-server` (ou `consul` avec consul.env) et `service-client`.
Notez le taux d’erreur, le temps de reprise et le comportement de chaque méthode.

## Tableau 1 et 2 (un exemplaire pour Eureka, un pour Consul)
| Méthode | Temps moyen (ms) | Débit (req/s) | CPU % | RAM (Mo) |
|---|---|---|---|---|
| RestTemplate | | | | |
| Feign | | | | |
| WebClient | | | | |

## Tableau 3 : résilience
| Panne | RestTemplate | Feign | WebClient |
|---|---|---|---|
| service-voiture | | | |
| discovery | | | |
| service-client | | | |

## Tableau 4 : simplicité
| Méthode | Configuration | Code d’appel | Complexité |
|---|---|---|---|
| RestTemplate | bean @LoadBalanced | URL écrite à la main | faible |
| Feign | @EnableFeignClients | interface déclarative | faible, la plus lisible |
| WebClient | builder @LoadBalanced, WebFlux | chaîne fluide + block() | moyenne |

## ScreenShots

<img width="307" height="139" alt="image" src="https://github.com/user-attachments/assets/edb27fb8-e890-4a81-8aa8-c1628edf0c8b" />
<img width="227" height="66" alt="image" src="https://github.com/user-attachments/assets/125029ff-5bf2-4da1-848d-25f93de3d559" />
<img width="336" height="70" alt="image" src="https://github.com/user-attachments/assets/6d3ed51c-1e0a-4f07-8d77-1846fd890502" />



