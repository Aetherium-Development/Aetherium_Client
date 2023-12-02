package club.aetherium.api.cosmetic.loader;

import java.io.File;
import java.io.InputStream;
import java.io.FileNotFoundException;
import java.nio.FloatBuffer;
import java.util.ArrayList;
import java.util.Scanner;

import org.lwjgl.BufferUtils;
import org.lwjgl.opengl.GL11;
import org.lwjgl.opengl.GL15;
import org.lwjgl.opengl.GL20;
import org.lwjgl.opengl.GL30;
import org.lwjgl.util.vector.Vector2f;
import org.lwjgl.util.vector.Vector3f;

import static org.lwjgl.opengl.GL11.*;
import static org.lwjgl.opengl.GL15.*;

/**
 * OBJloader class. Loads in Wavefront .obj file in to the program.
 *
 * @author Matthew Van der Bijl
 */
public class OBJLoader extends Object {
    /**
     * Constructs a new <code>OBJLoader</code>.
     */
    public OBJLoader() {
        super();
    }

    public int createDisplayList(Obj model) {
        int displayList = GL11.glGenLists(1);
        GL11.glNewList(displayList, GL_COMPILE);
        {
            this.renderVBO(model);
        }
        GL11.glEndList();
        return displayList;
    }

    /**
     * Renders a given <code>Obj</code> file using Vertex Buffer Objects (VBOs).
     *
     * @param model the <code>Obj</code> file to be rendered
     */
    public void renderVBO(Obj model) {
        GL11.glMaterialf(GL_FRONT, GL_SHININESS, 120);

        FloatBuffer buffer = storeInFloatBuffer(model);

        int vboId = glGenBuffers();
        glBindBuffer(GL_ARRAY_BUFFER, vboId);
        glBufferData(GL_ARRAY_BUFFER, buffer, GL_STATIC_DRAW);

        glEnableClientState(GL_VERTEX_ARRAY);
        glEnableClientState(GL_NORMAL_ARRAY);
        glEnableClientState(GL_TEXTURE_COORD_ARRAY);

        glEnable(GL_LIGHTING);

        glEnable(GL_LIGHT0);
        glLightModel(GL_LIGHT_MODEL_AMBIENT, asFloatBuffer(new float[]{0.2f, 0.2f, 0.2f, 1.0f}));

        glEnable(GL_COLOR_MATERIAL);
        glColorMaterial(GL_FRONT, GL_AMBIENT_AND_DIFFUSE);

        float[] lightPosition = {0.0f, 10.0f, 10.0f, 1.0f};
        glLight(GL_LIGHT0, GL_POSITION, asFloatBuffer(lightPosition));

        glEnable(GL_NORMALIZE);

        glVertexPointer(3, GL_FLOAT, 32, 0);
        glNormalPointer(GL_FLOAT, 32, 12);
        glTexCoordPointer(2, GL_FLOAT, 32, 24);

        glDrawArrays(GL_TRIANGLES, 0, calculateVerticesCount(model));

        glDisable(GL_NORMALIZE);
        glDisable(GL_LIGHT0);
        glDisable(GL_LIGHTING);
        glDisable(GL_COLOR_MATERIAL);

        glDisableClientState(GL_TEXTURE_COORD_ARRAY);
        glDisableClientState(GL_NORMAL_ARRAY);
        glDisableClientState(GL_VERTEX_ARRAY);

        glBindBuffer(GL_ARRAY_BUFFER, 0);
        glDeleteBuffers(vboId);
    }


    private FloatBuffer asFloatBuffer(float[] data) {
        FloatBuffer buffer = BufferUtils.createFloatBuffer(data.length);
        buffer.put(data);
        buffer.flip();
        return buffer;
    }

    private FloatBuffer storeInFloatBuffer(Obj model) {
        int verticesCount = calculateVerticesCount(model);
        FloatBuffer buffer = BufferUtils.createFloatBuffer(verticesCount * 8);

        for (Obj.Face face : model.getFaces()) {
            for (int i = 0; i < 3; i++) {
                Vector3f vertex = model.getVertices().get(face.getVertices()[i] - 1);
                Vector3f normal = model.getNormals().get(face.getNormals()[i] - 1);
                Vector2f texCoord = model.getTextureCoordinates().get(face.getTextureCoords()[i] - 1);

                buffer.put(vertex.x).put(vertex.y).put(vertex.z);
                buffer.put(normal.x).put(normal.y).put(normal.z);
                buffer.put(texCoord.x).put(texCoord.y);
            }
        }

        buffer.flip();
        return buffer;
    }

    private int calculateVerticesCount(Obj model) {
        // Calculate the total number of vertices
        return model.getFaces().size() * 3;
    }
    /**
     * @param file the file to be loaded
     * @return the loaded <code>Obj</code>
     * @throws java.io.FileNotFoundException thrown if the Obj file is not found
     */
    public Obj loadModel(File file, File mtl) throws FileNotFoundException {
        return this.loadModel(new Scanner(file), new Scanner(mtl));
    }

    /**
     * @param stream the stream to be loaded
     * @return the loaded <code>Obj</code>
     */
    public Obj loadModel(InputStream stream, InputStream mtl) {
        if(mtl != null) {
            return this.loadModel(new Scanner(stream), new Scanner(mtl));
        } else {
            return this.loadModel(new Scanner(stream), null);
        }
    }

    /**
     * @param sc the <code>Obj</code> to be loaded
     * @return the loaded <code>Obj</code>
     */
    public Obj loadModel(Scanner sc, Scanner mtl) {
        Obj model = new Obj();
        ArrayList<Vector2f> tempTextureCoords = new ArrayList<>(); // Temporary list to store texture coordinates
        while (sc.hasNextLine()) {
            String ln = sc.nextLine();
            Obj.Material mater = null;
            if (ln == null || ln.equals("") || ln.startsWith("#")) {
            } else {
                String[] split = ln.split(" ");
                switch (split[0]) {
                    case "mtllib":
//                        model.setLib(loadMTL(mtl));
                        break;
                    case "v":
                        model.getVertices().add(new Vector3f(
                                Float.parseFloat(split[1]),
                                Float.parseFloat(split[2]),
                                Float.parseFloat(split[3])
                        ));
                        break;
                    case "vn":
                        model.getNormals().add(new Vector3f(
                                Float.parseFloat(split[1]),
                                Float.parseFloat(split[2]),
                                Float.parseFloat(split[3])
                        ));
                        break;
                    case "vt":
                        tempTextureCoords.add(new Vector2f(
                                Float.parseFloat(split[1]),
                                1.0f - Float.parseFloat(split[2]) // Invert y-coordinate to match OpenGL convention
                        ));
                        break;
                    case "usemtl":
                        if(model.getLib() != null) {
                            mater = model.getLib().getMaterial(split[1]);
                        }
                        break;
                    case "f":
                        model.getFaces().add(new Obj.Face(
                                new int[]{
                                        Integer.parseInt(split[1].split("/")[0]),
                                        Integer.parseInt(split[2].split("/")[0]),
                                        Integer.parseInt(split[3].split("/")[0])
                                },
                                new int[]{
                                        Integer.parseInt(split[1].split("/")[1]),
                                        Integer.parseInt(split[2].split("/")[1]),
                                        Integer.parseInt(split[3].split("/")[1])
                                },
                                new int[]{
                                        Integer.parseInt(split[1].split("/")[2]),
                                        Integer.parseInt(split[2].split("/")[2]),
                                        Integer.parseInt(split[3].split("/")[2])
                                },
                                mater
                        ));
                        break;
                    case "s":
                        model.setSmoothShadingEnabled(!ln.contains("off"));
                        break;
                    default:
                        System.err.println("[OBJ] Unknown Line: " + ln);
                }
            }
        }

        model.getTextureCoordinates().addAll(tempTextureCoords);

        sc.close();
        return model;
    }

    /**
     * Load the MTL file associated with the OBJ file.
     *
     * @param mtlFile the MTL file to be loaded
     * @return the loaded <code>MTL</code>
     * @throws FileNotFoundException thrown if the MTL file is not found
     */
    public MTL loadMTL(File mtlFile) throws FileNotFoundException {
        return this.loadMTL(new Scanner(mtlFile));
    }

    /**
     * Load the MTL file associated with the OBJ file.
     *
     * @param stream the stream to be loaded
     * @return the loaded <code>MTL</code>
     */
    public MTL loadMTL(InputStream stream) {
        return this.loadMTL(new Scanner(stream));
    }

    /**
     * Load the MTL file associated with the OBJ file.
     *
     * @param sc the <code>MTL</code> to be loaded
     * @return the loaded <code>MTL</code>
     */
    public MTL loadMTL(Scanner sc) {
        MTL mtl = new MTL();
        String currentMaterial = null;

        while (sc.hasNextLine()) {
            String ln = sc.nextLine();
            if (ln == null || ln.equals("") || ln.startsWith("#")) {
            } else {
                String[] split = ln.split(" ");
                switch (split[0]) {
                    case "newmtl":
                        currentMaterial = split[1];
                        mtl.addMaterial(currentMaterial, null, 0f);
                        break;
                    case "Ns":
                        if (currentMaterial != null) {
                            mtl.getMaterial(currentMaterial).setShininess(Float.parseFloat(split[1]));
                        }
                        break;
                    case "Kd":
                        if (currentMaterial != null) {
                            mtl.getMaterial(currentMaterial).setDiffuseColor(new Vector3f(Float.parseFloat(split[1]), Float.parseFloat(split[2]), Float.parseFloat(split[3])));
                        }
                        break;
                    default:
                        System.err.println("[MTL] Unknown Line: " + ln);
                }
            }
        }
        sc.close();
        return mtl;
    }
}
