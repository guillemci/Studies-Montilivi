from django.db import models

class Categoria(models.Model):
    nom = models.CharField(max_length=100)

    def nom_majuscules(self):
        return self.nom.upper()

    def __str__(self):
        return f"{self.id},{self.nom}"

    def total_productes(self):
        return self.producte_set.count()



class Producte(models.Model):
    nom = models.CharField(max_length=200)
    preu_base = models.DecimalField(max_digits=10, decimal_places=2)
    categoria = models.ForeignKey(Categoria, on_delete=models.CASCADE)

    def categoria_id(self):
        return self.categoria.id if self.categoria else "-"

    def __str__(self):
        return f"{self.id},{self.nom},{self.preu_base},{self.categoria_id}"

class Proveidor(models.Model):
    nom = models.CharField(max_length=100)
    adreca = models.CharField(max_length=200)
    telefon = models.CharField(max_length=20)

    def __str__(self):
        return f"{self.id},{self.nom},{self.adreca},{self.telefon}"

class ProducteProveidor(models.Model):
    producte = models.ForeignKey(Producte, on_delete=models.CASCADE)
    proveidor = models.ForeignKey(Proveidor, on_delete=models.CASCADE)
    preu = models.DecimalField(max_digits=10, decimal_places=2)
    estoc = models.PositiveIntegerField(default=0)

    def categoria_id(self):
        return self.producte.categoria.id if self.producte and self.producte.categoria else "-"

    def __str__(self):
        return f"{self.id},{self.producte.nom},{self.proveidor.nom},{self.preu},{self.estoc},{self.categoria_id()}"