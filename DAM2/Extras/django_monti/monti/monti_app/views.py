from django.http import HttpResponse

def inici(request):
    return HttpResponse("Hola! Benvingut a monti_app")