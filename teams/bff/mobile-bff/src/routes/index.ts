import { Router } from 'express';
import mobile-bffRoutes from './mobile-bff.routes';

const router = Router();

router.use('/mobile-bffs', mobile-bffRoutes);

export default router;
