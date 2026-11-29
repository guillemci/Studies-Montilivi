from django.http import HttpResponse
from django.shortcuts import render
from .models import Question

def index(request):
    questions = Question.objects.order_by("-pub_date")[:5]
    context = {"questions": questions}
    return render(request, "index.html", context)

def detail(request, question_id):
    return HttpResponse("estas mirant a la pregunta %s." % question_id)

def results(request, question_id):
    response = "estas mirant els resultats de la pregunta %s."
    return HttpResponse(response % question_id)

def vote(request, question_id):
    return HttpResponse("estas votant a la pregunta %s." % question_id)