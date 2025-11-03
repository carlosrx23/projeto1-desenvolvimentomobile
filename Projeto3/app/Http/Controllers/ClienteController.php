<?php

namespace App\Http\Controllers;

use Illuminate\Http\Request;

use App\Models\Aluno;
use GuzzleHttp\Client;

class ClienteController extends Controller
{
    /**
     * Display a listing of the resource.
     */
    public function index()
    {
        //return 'Lista de Alunos';
        return Aluno::all();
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
        $aluno = new Aluno();
        $aluno->nome= $request->nome;
        $aluno->idade= $request->idade;
        $aluno->email= $request->email;
        $aluno->sala= $request->sala;

        $aluno->save();
        return $aluno;
    }

    /**
     * Display the specified resource.
     */
    public function show(string $id)
    {
        return "Exibe um aluno especifico - ID: $id";
    }

    /**
     * Show the form for editing the specified resource.
     */
    public function edit(string $id)
    {
        return 'Formulário para alteração de Alunos - ID: ' . $id;
    }

    /**
     * Update the specified resource in storage.
     */
    public function update(Request $request, string $id)
    {
        $aluno = Aluno::find($id);
        $aluno->nome= $request->nome;
        $aluno->idade= $request->idade;
        $aluno->email= $request->email;
        $aluno->sala= $request->sala;
        
        $aluno->update();
        return $aluno;
    }

    /**
     * Remove the specified resource from storage.
     */
    public function destroy(string $id)
    {
        //return 'Exclusão de Alunos - ID: ' . $id;
        
        $aluno = Aluno::find($id);
        $aluno->delete();
        return $aluno;
    }
}