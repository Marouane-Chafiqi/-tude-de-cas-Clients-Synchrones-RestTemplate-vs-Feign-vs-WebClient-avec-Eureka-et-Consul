#!/usr/bin/env bash
# Usage : bash run-tests.sh eureka   (ou consul), après le démarrage des services
D=${1:-eureka}
JMETER=${JMETER:-jmeter}
mkdir -p results/$D
for m in rest feign webclient; do
  for t in 10 50 100 200 500; do
    out=results/$D/$m-$t
    echo "== $out"
    (sleep 30; docker stats --no-stream > $out-cpu.txt) &
    $JMETER -n -t load.jmx -Jthreads=$t -Jmethod=$m -l $out.jtl -e -o $out-report > $out.txt
    wait
  done
done
