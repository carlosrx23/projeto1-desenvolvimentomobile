<?php

namespace App\Http\Controllers;

use Illuminate\Http\Request;
use App\Models\Turma;

class TurmaController extends Controller
{
        
     /**
     * Display a listing of the resource.
     */
    public function index()
    {
        //return 'Lista de turmas';
        return Turma::all();
    }

    /**
     * Show the form for creating a new resource.
     */
    public function create()
    {
        return 'Formulário ';
    }

    /**
     * Store a newly created resource in storage.
     */
    public function store(Request $request)
    {
        //RESPONSAVEL POR GRAVAR OS USUÁRIOS NO BD, ATRAVÉS DE UM FORMULÁRIO.
        $turma = new Turma();
        $turma->nome= $request->nome;
        $turma->ano= $request->ano;

        $turma->save();
        return $turma;
    }

    /**
     * Display the specified resource.
     */
    public function show(string $id)
    {
        return "Exibe uma turma especifico - ID: $id";
    }

    /**
     * Show the form for editing the specified resource.
     */
    public function edit(string $id)
    {
        return 'Formulário para alteração de turmas - ID: ' . $id;
    }

    /**
     * Update the specified resource in storage.
     */
    public function update(Request $request, string $id)
    {
        $turma = Turma::find($id);
        $turma->nome= $request->nome;
        $turma->ano= $request->ano;

        
        $turma->update();
        return $turma;
    }

    /**
     * Remove the specified resource from storage.
     */
    public function destroy(string $id)
    {
        //return 'Exclusão de turmas - ID: ' . $id;
        
        $turma = Turma::find($id);
        $turma->delete();
        return $turma;
    }
}
