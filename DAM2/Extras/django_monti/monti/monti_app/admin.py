from django.contrib import admin
from .models import Producte, Categoria



@admin.register(Producte)
class ProducteAdmin(admin.ModelAdmin):
    list_display = ("__str__", 'id', 'nom', 'preu_base', 'categoria_id')

class ProducteInline(admin.TabularInline):
    model = Producte
    extra = 1

@admin.register(Categoria)
class CategoriaAdmin(admin.ModelAdmin):
    list_display = ("__str__", 'id', 'nom')
    inlines = [ProducteInline]