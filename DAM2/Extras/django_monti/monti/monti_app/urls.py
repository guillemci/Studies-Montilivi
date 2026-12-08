from django.urls import path
from . import views

urlpatterns = [
    path('', views.inici, name='inici'),
]