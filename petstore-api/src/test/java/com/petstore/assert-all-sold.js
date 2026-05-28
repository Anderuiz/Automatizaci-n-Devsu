function fn(args) {
  var allSold = args.allSold;
  var total   = args.total;
  if (allSold.length !== total) {
    karate.fail('Se esperaba que TODOS los ' + total +
      ' resultados tuvieran status=sold, pero solo ' +
      allSold.length + ' lo tenían.');
  }
  karate.log('OK: Los ' + total + ' resultados tienen status=sold');
}
